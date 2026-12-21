package com.example.data

import android.content.Context
import androidx.room.ColumnInfo
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "learning_profile")
data class ProfileEntity(
    @PrimaryKey val id: Int = 1,
    val dailyGoal: Int = 10,
    val currentStreak: Int = 0,
    val lastStudyEpochDay: Long = 0L,
    val todayWordsCount: Int = 0,
    val todayEpochDay: Long = 0L,
    val completedLessonIdsCsv: String = ""
)

@Entity(tableName = "daily_study_log")
data class DailyStudyLogEntity(
    @PrimaryKey val isoDate: String,
    val wordsCount: Int
)

@Entity(tableName = "word_progress")
data class WordProgressEntity(
    @PrimaryKey val wordId: String,
    val status: String,
    val bookmarked: Boolean,
    val personalNote: String,
    val reviewCount: Int,
    val updatedAtMillis: Long,
    @ColumnInfo(defaultValue = "0") val repetitions: Int = 0,
    @ColumnInfo(defaultValue = "0") val intervalDays: Int = 0,
    @ColumnInfo(defaultValue = "2.5") val easeFactor: Double = SpacedRepetition.DEFAULT_EASE,
    @ColumnInfo(defaultValue = "0") val dueAtMillis: Long = 0L
)

@Entity(tableName = "custom_words")
data class CustomWordEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val term: String,
    val meaning: String,
    val exampleSentence: String,
    val bookmarked: Boolean,
    val mastered: Boolean,
    val createdAtMillis: Long,
    @ColumnInfo(defaultValue = "0") val repetitions: Int = 0,
    @ColumnInfo(defaultValue = "0") val intervalDays: Int = 0,
    @ColumnInfo(defaultValue = "2.5") val easeFactor: Double = SpacedRepetition.DEFAULT_EASE,
    @ColumnInfo(defaultValue = "0") val dueAtMillis: Long = 0L
)

@Dao
interface WellspokenDao {
    @Query("SELECT * FROM learning_profile WHERE id = 1")
    fun observeProfile(): Flow<ProfileEntity?>

    @Query("SELECT * FROM learning_profile WHERE id = 1")
    suspend fun getProfileOnce(): ProfileEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProfile(profile: ProfileEntity)

    @Query("SELECT * FROM daily_study_log ORDER BY isoDate DESC LIMIT 30")
    fun observeStudyLogs(): Flow<List<DailyStudyLogEntity>>

    @Query("SELECT * FROM daily_study_log WHERE isoDate = :isoDate")
    suspend fun getStudyLog(isoDate: String): DailyStudyLogEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertStudyLog(log: DailyStudyLogEntity)

    @Query("SELECT * FROM word_progress")
    fun observeAllWordProgress(): Flow<List<WordProgressEntity>>

    @Query("SELECT * FROM word_progress WHERE wordId = :wordId")
    suspend fun getWordProgressOnce(wordId: String): WordProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertWordProgress(entity: WordProgressEntity)

    @Query("SELECT * FROM custom_words ORDER BY createdAtMillis DESC")
    fun observeCustomWords(): Flow<List<CustomWordEntity>>

    @Query("SELECT * FROM custom_words WHERE id = :id")
    suspend fun getCustomWordOnce(id: Long): CustomWordEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCustomWord(entity: CustomWordEntity)

    @Query("SELECT * FROM word_progress WHERE dueAtMillis > 0 AND dueAtMillis <= :nowMillis ORDER BY dueAtMillis ASC")
    suspend fun getDueWordProgress(nowMillis: Long): List<WordProgressEntity>

    @Query("DELETE FROM custom_words WHERE id = :id")
    suspend fun deleteCustomWordById(id: Long)
}

@Database(
    entities = [
        ProfileEntity::class,
        DailyStudyLogEntity::class,
        WordProgressEntity::class,
        CustomWordEntity::class
    ],
    version = 2,
    exportSchema = true
)
abstract class WellspokenDatabase : RoomDatabase() {
    abstract fun wellspokenDao(): WellspokenDao

    companion object {
        @Volatile
        private var INSTANCE: WellspokenDatabase? = null

        /** Adds spaced-repetition columns. Words reviewed before v2 become due immediately. */
        val MIGRATION_1_2: Migration = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                for (table in listOf("word_progress", "custom_words")) {
                    db.execSQL("ALTER TABLE $table ADD COLUMN repetitions INTEGER NOT NULL DEFAULT 0")
                    db.execSQL("ALTER TABLE $table ADD COLUMN intervalDays INTEGER NOT NULL DEFAULT 0")
                    db.execSQL("ALTER TABLE $table ADD COLUMN easeFactor REAL NOT NULL DEFAULT 2.5")
                    db.execSQL("ALTER TABLE $table ADD COLUMN dueAtMillis INTEGER NOT NULL DEFAULT 0")
                }
                db.execSQL(
                    "UPDATE word_progress SET dueAtMillis = CAST(strftime('%s','now') AS INTEGER) * 1000 " +
                        "WHERE reviewCount > 0"
                )
            }
        }

        fun getInstance(context: Context): WellspokenDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    WellspokenDatabase::class.java,
                    "wellspoken_local.db"
                ).addMigrations(MIGRATION_1_2).build().also { INSTANCE = it }
            }
        }
    }
}
