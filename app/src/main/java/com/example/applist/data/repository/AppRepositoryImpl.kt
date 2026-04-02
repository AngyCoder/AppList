package com.example.applist.data.repository

import android.util.Log
import com.example.applist.data.api.CatalogApi
import com.example.applist.data.local.AppDetailsDao
import com.example.applist.data.mapper.AppDetailsEntityMapper
import com.example.applist.data.mapper.AppDetailsMapper
import com.example.applist.domain.model.AppDetails
import com.example.applist.domain.repository.AppRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private const val TAG = "AppRepository"

@Singleton
class AppRepositoryImpl @Inject constructor(
    private val api: CatalogApi,
    private val dao: AppDetailsDao,
    private val mapper: AppDetailsMapper,
    private val entityMapper: AppDetailsEntityMapper
) : AppRepository {

    override fun observeAppDetails(appId: String): Flow<AppDetails> {
        Log.d(TAG, "observeAppDetails called for id: $appId")
        return dao.getAppDetails(appId).map { entity ->
            Log.d(TAG, "Entity from DB: $entity")
            if (entity != null) {
                Log.d(TAG, "Returning from DB")
                entityMapper.toDomain(entity)
            } else {
                Log.d(TAG, "No entity in DB, fetching from network")
                val dto = api.getAppDetails(appId)
                Log.d(TAG, "DTO from network: $dto")
                val domain = mapper.map(dto)
                val newEntity = entityMapper.toEntity(domain)
                dao.insertAppDetails(newEntity)
                Log.d(TAG, "Saved to DB, returning domain")
                domain
            }
        }
    }

    override suspend fun toggleWishlist(appId: String) {
        Log.d(TAG, "toggleWishlist called for id: $appId")
        val currentEntity = dao.getAppDetails(appId).firstOrNull()
        currentEntity?.let {
            val newStatus = !it.isInWishlist
            Log.d(TAG, "Updating wishlist status to: $newStatus")
            dao.updateWishlistStatus(appId, newStatus)
        }
    }
}