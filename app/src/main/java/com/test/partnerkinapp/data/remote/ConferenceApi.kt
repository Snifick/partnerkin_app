package com.test.partnerkinapp.data.remote

import com.test.partnerkinapp.data.model.ConferenceDetailResponse
import com.test.partnerkinapp.data.model.ConferencesResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class ConferenceApi(private val client: HttpClient) {
    
    companion object {
        private const val BASE_URL = "https://partnerkin.com/api_ios_test"
        private const val API_KEY = "DMwdj29q@S29shslok2"
    }
    
    suspend fun getConferences(page: Int = 1): ConferencesResponse {
        return client.get("$BASE_URL/list") {
            parameter("api_key", API_KEY)
            parameter("page", page)
        }.body()
    }
    
    suspend fun getConferenceDetail(conferenceId: Int): ConferenceDetailResponse {
        return client.get("$BASE_URL/view") {
            parameter("api_key", API_KEY)
            parameter("id", conferenceId)
        }.body()
    }
}

