package com.test.partnerkinapp.data.repository

import com.test.partnerkinapp.data.model.ConferenceDetail
import com.test.partnerkinapp.data.model.ConferenceItem
import com.test.partnerkinapp.data.remote.ConferenceApi
import com.test.partnerkinapp.domain.repository.ConferenceRepository
import com.test.partnerkinapp.domain.util.Result
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ConferenceRepositoryImpl(
    private val api: ConferenceApi
) : ConferenceRepository {
    
    override suspend fun getConferences(page: Int): Result<List<ConferenceItem>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = api.getConferences(page)
                if (response.error == null) {
                    Result.Success(response.data.result)
                } else {
                    Result.Error(Exception(response.error))
                }
            } catch (e: Exception) {
                Result.Error(e)
            }
        }
    }
    
    override suspend fun getConferenceDetail(conferenceId: Int): Result<ConferenceDetail> {
        return withContext(Dispatchers.IO) {
            try {
                val response = api.getConferenceDetail(conferenceId)
                if (response.error == null) {
                    Result.Success(response.data)
                } else {
                    Result.Error(Exception(response.error))
                }
            } catch (e: Exception) {
                Result.Error(e)
            }
        }
    }
}

