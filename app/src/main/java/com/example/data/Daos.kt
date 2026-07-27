package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface WorkoutDao {
    @Query("SELECT * FROM workout_logs ORDER BY timestamp DESC")
    fun getAllWorkouts(): Flow<List<WorkoutLogEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWorkout(workout: WorkoutLogEntity): Long

    @Query("SELECT COUNT(*) FROM workout_logs")
    suspend fun getWorkoutCount(): Int
}

@Dao
interface ReadinessDao {
    @Query("SELECT * FROM daily_readiness WHERE date = :date LIMIT 1")
    fun getReadinessForDate(date: String): Flow<DailyReadinessEntity?>

    @Query("SELECT * FROM daily_readiness ORDER BY date DESC LIMIT 1")
    fun getLatestReadiness(): Flow<DailyReadinessEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReadiness(readiness: DailyReadinessEntity)
}

@Dao
interface UserProfileDao {
    @Query("SELECT * FROM user_profile WHERE id = 1 LIMIT 1")
    fun getUserProfile(): Flow<UserProfileEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProfile(profile: UserProfileEntity)

    @Update
    suspend fun updateProfile(profile: UserProfileEntity)
}
