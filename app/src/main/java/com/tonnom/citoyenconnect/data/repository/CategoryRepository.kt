package com.tonnom.citoyenconnect.data.repository

import com.tonnom.citoyenconnect.data.local.dao.CategoryDao
import com.tonnom.citoyenconnect.data.local.entity.CategoryEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CategoryRepository @Inject constructor(
    private val dao: CategoryDao
) {
    fun getAllCategories(): Flow<List<CategoryEntity>> = dao.getAllCategories()

    suspend fun addCategory(name: String) {
        dao.insert(CategoryEntity(name = name))
    }

    suspend fun deleteCategory(category: CategoryEntity) {
        dao.delete(category)
    }
}