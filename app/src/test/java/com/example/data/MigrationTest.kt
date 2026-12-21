package com.example.data

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/** Proves a real v1 database (with user data) upgrades to v2 without losing anything. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class MigrationTest {

    private val dbName = "migration_test.db"

    private fun createV1Database(context: Context) {
        val file = context.getDatabasePath(dbName)
        file.parentFile?.mkdirs()
        SQLiteDatabase.openOrCreateDatabase(file, null).use { db ->
            db.execSQL(
                "CREATE TABLE learning_profile (id INTEGER NOT NULL, dailyGoal INTEGER NOT NULL, " +
                    "currentStreak INTEGER NOT NULL, lastStudyEpochDay INTEGER NOT NULL, " +
                    "todayWordsCount INTEGER NOT NULL, todayEpochDay INTEGER NOT NULL, " +
                    "completedLessonIdsCsv TEXT NOT NULL, PRIMARY KEY(id))"
            )
            db.execSQL("CREATE TABLE daily_study_log (isoDate TEXT NOT NULL, wordsCount INTEGER NOT NULL, PRIMARY KEY(isoDate))")
            db.execSQL(
                "CREATE TABLE word_progress (wordId TEXT NOT NULL, status TEXT NOT NULL, bookmarked INTEGER NOT NULL, " +
                    "personalNote TEXT NOT NULL, reviewCount INTEGER NOT NULL, updatedAtMillis INTEGER NOT NULL, " +
                    "PRIMARY KEY(wordId))"
            )
            db.execSQL(
                "CREATE TABLE custom_words (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, term TEXT NOT NULL, " +
                    "meaning TEXT NOT NULL, exampleSentence TEXT NOT NULL, bookmarked INTEGER NOT NULL, " +
                    "mastered INTEGER NOT NULL, createdAtMillis INTEGER NOT NULL)"
            )
            db.execSQL("INSERT INTO learning_profile VALUES (1, 20, 5, 100, 3, 100, 'book_1')")
            db.execSQL("INSERT INTO word_progress VALUES ('reviewed', 'MASTERED', 1, 'my note', 4, 1)")
            db.execSQL("INSERT INTO word_progress VALUES ('untouched', 'NEW', 0, '', 0, 1)")
            db.execSQL("INSERT INTO custom_words VALUES (1, 'serendipity', 'a happy accident', 'What serendipity!', 1, 0, 5)")
            db.version = 1
        }
    }

    @Test
    fun `v1 data survives migration and reviewed words become due`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        context.deleteDatabase(dbName)
        createV1Database(context)

        val db = Room.databaseBuilder(context, WellspokenDatabase::class.java, dbName)
            .addMigrations(WellspokenDatabase.MIGRATION_1_2)
            .allowMainThreadQueries()
            .build()
        try {
            val dao = db.wellspokenDao()
            runBlocking {
                val profile = dao.getProfileOnce()
                assertNotNull(profile)
                assertEquals(20, profile!!.dailyGoal)
                assertEquals(5, profile.currentStreak)

                val reviewed = dao.getWordProgressOnce("reviewed")!!
                assertEquals("my note", reviewed.personalNote)
                assertEquals(4, reviewed.reviewCount)
                assertEquals(SpacedRepetition.DEFAULT_EASE, reviewed.easeFactor, 1e-9)
                assertTrue("legacy reviewed word should be due", reviewed.dueAtMillis in 1..System.currentTimeMillis())

                val untouched = dao.getWordProgressOnce("untouched")!!
                assertEquals(0L, untouched.dueAtMillis)

                val custom = dao.getCustomWordOnce(1)!!
                assertEquals("serendipity", custom.term)
                assertEquals(0L, custom.dueAtMillis)

                assertEquals(listOf("reviewed"), dao.getDueWordProgress(System.currentTimeMillis()).map { it.wordId })
            }
        } finally {
            db.close()
            context.deleteDatabase(dbName)
        }
    }
}
