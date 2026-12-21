# Plan 001

1. `data/SpacedRepetition.kt`: pure object, no Android deps (`SrsState`, `schedule`, `isDue`).
2. DB v2: columns `repetitions`, `intervalDays`, `easeFactor`, `dueAtMillis` on `word_progress`; `dueAtMillis`
   (+ the other three) on `custom_words`. `MIGRATION_1_2` uses ALTER TABLE with defaults and backfills legacy reviewed
   words as due now. `exportSchema = true`, schemas in `app/schemas`.
3. Repository: `recordReview(wordId, remembered)` / `recordCustomReview(id, remembered)`. Existing `upsertWordProgress` untouched.
4. ViewModel: `markCurrentCard` calls the new methods; `startDueReview(data)`; `DashboardData.dueCount`.
5. UI: third button row in Wordbook, wired through MainActivity.
6. Hygiene: AutoMirrored icons, real backup rules, R8 for release.
