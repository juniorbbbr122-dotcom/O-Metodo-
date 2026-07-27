package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MindsetRepository(private val db: AppDatabase) {
    val workoutLogs: Flow<List<WorkoutLogEntity>> = db.workoutDao().getAllWorkouts()
    val userProfile: Flow<UserProfileEntity> = db.userProfileDao().getUserProfile().map {
        it ?: UserProfileEntity()
    }
    
    fun getReadinessForToday(): Flow<DailyReadinessEntity?> {
        val today = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
        return db.readinessDao().getReadinessForDate(today)
    }

    suspend fun saveWorkout(workout: WorkoutLogEntity): Long {
        return db.workoutDao().insertWorkout(workout)
    }

    suspend fun saveReadiness(readiness: DailyReadinessEntity) {
        db.readinessDao().insertReadiness(readiness)
    }

    suspend fun updateProfile(profile: UserProfileEntity) {
        db.userProfileDao().insertProfile(profile)
    }

    suspend fun ensureDefaultProfileCreated() {
        val current = db.userProfileDao().getUserProfile()
        // If not present, insert default profile
        db.userProfileDao().insertProfile(UserProfileEntity())
    }
}
