# Spec 001: Spaced repetition ("Review due")

## Problem
Flashcard practice always replays the same first 12 unlocked words. Progress stores only
`status` and `reviewCount`, so nothing tells the learner which words are about to be forgotten.

## Requirements
- FR1: Every flashcard answer ("Got it" / "Still learning") schedules the next review of that word.
- FR2: Scheduling is a binary SM-2 variant: forgot resets to 1 day, ease -0.2 (min 1.3);
  remembered grows the interval 1d, 3d, then `interval * ease`; ease +0.05 (max 3.0); interval capped at 365 days.
- FR3: Applies to book vocabulary and personal (custom) words.
- FR4: Wordbook shows a "Review due (N)" button. It starts a session with only due words, most overdue first, max 16.
  If none are due, a snackbar says so.
- FR5: Words reviewed before this feature shipped (`reviewCount > 0`) become due at upgrade time.
- FR6: Existing user data MUST survive the upgrade (Room migration 1 to 2, no destructive fallback).

## Out of scope
Notifications, pronunciation recording, content externalisation (tracked as follow-ups).

## Acceptance
- Unit tests cover the scheduler (first review, lapse, growth, caps, due ordering).
- A Robolectric test opens a v1 database containing data and asserts it migrates to v2 with data intact and defaults set.
- `assembleDebug`, `testDebugUnitTest` pass.
