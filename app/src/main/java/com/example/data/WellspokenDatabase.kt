package com.example.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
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
    val updatedAtMillis: Long
)

@Entity(tableName = "custom_words")
data class CustomWordEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val term: String,
    val meaning: String,
    val exampleSentence: String,
    val bookmarked: Boolean,
    val mastered: Boolean,
    val createdAtMillis: Long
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
    version = 1,
    exportSchema = false
)
abstract class WellspokenDatabase : RoomDatabase() {
    abstract fun wellspokenDao(): WellspokenDao

    companion object {
        @Volatile
        private var INSTANCE: WellspokenDatabase? = null

        fun getInstance(context: Context): WellspokenDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    WellspokenDatabase::class.java,
                    "wellspoken_local.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
