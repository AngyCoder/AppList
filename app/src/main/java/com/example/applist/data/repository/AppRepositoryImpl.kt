package com.example.applist.data.repository

import com.example.applist.data.api.CatalogApi
import com.example.applist.data.local.AppDetailsDao
import com.example.applist.data.mapper.AppDetailsEntityMapper
import com.example.applist.data.mapper.AppDetailsMapper
import com.example.applist.domain.model.AppDetails
import com.example.applist.domain.repository.AppRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppRepositoryImpl @Inject constructor(
    private val api: CatalogApi,
    private val dao: AppDetailsDao,
    private val mapper: AppDetailsMapper,
    private val entityMapper: AppDetailsEntityMapper
) : AppRepository {

    override suspend fun getAppDetails(appId: String): Flow<AppDetails> {
        return dao.getAppDetails(appId).map { entity ->
            if (entity != null) {
                // Данные есть в БД → возвращаем из кэша
                entityMapper.toDomain(entity)
            } else {
                // Данных нет в БД → идем в сеть
                val dto = api.getAppDetails(appId)
                val domain = mapper.map(dto)
                val newEntity = entityMapper.toEntity(domain)

                // Сохраняем в БД на IO потоке
                withContext(Dispatchers.IO) {
                    dao.insertAppDetails(newEntity)
                }

                domain
            }
        }
    }
}