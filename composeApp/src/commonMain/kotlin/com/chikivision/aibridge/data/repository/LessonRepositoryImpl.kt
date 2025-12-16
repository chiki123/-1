package com.chikivision.aibridge.data.repository

import com.chikivision.aibridge.database.AppDatabase
import com.chikivision.aibridge.database.LessonEntity
import com.chikivision.aibridge.database.ModuleEntity

class LessonRepositoryImpl(db: AppDatabase) {
    private val queries = db.appDatabaseQueries

    suspend fun getAllModules(): List<ModuleEntity> {
        return queries.getAllModules().executeAsList()
    }

    suspend fun getLessonsByModule(moduleId: String): List<LessonEntity> {
        return queries.getLessonsByModule(moduleId).executeAsList()
    }
}