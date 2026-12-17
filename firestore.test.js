const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_123";
const BOB_UID = "bob_456";

const [emulatorHost, emulatorPortStr] = (
  process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085"
).split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

function pastDate(offsetMs = 5000) {
  return new Date(Date.now() - offsetMs);
}

test("Unauthenticated users cannot read or write any Wellspoken collection", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const ts = pastDate();

  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("users").get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("wordProgress").get()
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("customWords").get()
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      dailyGoal: 10,
      currentStreak: 1,
      lastStudyEpochDay: 20437,
      todayWordsCount: 3,
      todayEpochDay: 20437,
      completedLessonIds: [],
      studyHistory: { "2026-12-15": 3 },
      createdAt: ts,
      updatedAt: ts,
    })
  );
});

test("UserLearningProfile: owner create, partial update, immutable guards & validation", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = pastDate(10000);

  // Valid create matching Kotlin payload
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      dailyGoal: 10,
      currentStreak: 1,
      lastStudyEpochDay: 20437,
      todayWordsCount: 4,
      todayEpochDay: 20437,
      completedLessonIds: ["a1_greetings"],
      studyHistory: { "2026-12-15": 4 },
      createdAt: created,
      updatedAt: created,
    })
  );

  // Valid get
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).get());

  // Listing /users is always forbidden
  await assertFails(aliceDb.collection("users").get());

  // Valid partial update preserving createdAt and userId
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      dailyGoal: 20,
      todayWordsCount: 6,
      studyHistory: { "2026-12-15": 6 },
      updatedAt: pastDate(1000),
    })
  );

  // Invalid dailyGoal rejected
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      dailyGoal: 99,
      updatedAt: pastDate(1000),
    })
  );

  // Mutating createdAt rejected
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      createdAt: pastDate(500),
      updatedAt: pastDate(500),
    })
  );

  // Ghost field shadow update rejected
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      isAdmin: true,
      updatedAt: pastDate(500),
    })
  );

  // Future timestamp rejected
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      dailyGoal: 5,
      updatedAt: new Date(Date.now() + 60000),
    })
  );
});

test("WordProgress: owner CRUD, list query alignment, cross-user denial & bounds", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const created = pastDate(10000);

  const wordRef = aliceDb
    .collection("users")
    .doc(ALICE_UID)
    .collection("wordProgress")
    .doc("w_a1_01");

  // Create without optional personalNote (mirrors Kotlin filterValues { it != null })
  await assertSucceeds(
    wordRef.set({
      userId: ALICE_UID,
      wordId: "w_a1_01",
      status: "LEARNING",
      bookmarked: true,
      reviewCount: 1,
      createdAt: created,
      updatedAt: created,
    })
  );

  // List subcollection succeeds for owner (including empty or populated)
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("wordProgress").get()
  );

  // Partial update adding personalNote and promoting to MASTERED
  await assertSucceeds(
    wordRef.update({
      status: "MASTERED",
      personalNote: "Use when greeting someone politely",
      reviewCount: 2,
      updatedAt: pastDate(1000),
    })
  );

  // Invalid status rejected
  await assertFails(
    wordRef.update({
      status: "INVALID_STATE",
      updatedAt: pastDate(500),
    })
  );

  // Oversized personalNote rejected (>160 chars)
  await assertFails(
    wordRef.update({
      personalNote: "x".repeat(161),
      updatedAt: pastDate(500),
    })
  );

  // Cross-user access denied
  await assertFails(
    bobDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("wordProgress")
      .doc("w_a1_01")
      .get()
  );
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).collection("wordProgress").get()
  );
  await assertFails(
    bobDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("wordProgress")
      .doc("w_a1_01")
      .update({ bookmarked: false, updatedAt: pastDate(500) })
  );
});

test("CustomWords: owner create/update/delete, no @DocumentId field, and cross-user denial", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const created = pastDate(10000);

  const customCol = aliceDb
    .collection("users")
    .doc(ALICE_UID)
    .collection("customWords");

  // Valid create (no `id` key because Kotlin uses @DocumentId)
  await assertSucceeds(
    customCol.doc("cw_1").set({
      userId: ALICE_UID,
      term: "serendipity",
      meaning: "Finding something good by happy chance",
      exampleSentence: "Meeting my mentor at that café was pure serendipity.",
      bookmarked: true,
      mastered: false,
      createdAt: created,
      updatedAt: created,
    })
  );

  // Reject payload carrying unexpected `id` field
  await assertFails(
    customCol.doc("cw_2").set({
      id: "cw_2",
      userId: ALICE_UID,
      term: "eloquent",
      meaning: "Fluent and persuasive in speaking",
      bookmarked: true,
      mastered: false,
      createdAt: created,
      updatedAt: created,
    })
  );

  // Valid partial update
  await assertSucceeds(
    customCol.doc("cw_1").update({
      mastered: true,
      updatedAt: pastDate(1000),
    })
  );

  // List succeeds for owner
  await assertSucceeds(customCol.get());

  // Cross-user read & delete denied
  await assertFails(
    bobDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("customWords")
      .doc("cw_1")
      .get()
  );
  await assertFails(
    bobDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("customWords")
      .doc("cw_1")
      .delete()
  );

  // Owner delete succeeds
  await assertSucceeds(customCol.doc("cw_1").delete());
});
