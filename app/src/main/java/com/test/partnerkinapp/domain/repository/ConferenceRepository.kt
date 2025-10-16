package com.test.partnerkinapp.domain.repository

import com.test.partnerkinapp.data.model.ConferenceDetail
import com.test.partnerkinapp.data.model.ConferenceItem
import com.test.partnerkinapp.domain.util.Result

interface ConferenceRepository {
    suspend fun getConferences(page: Int = 1): Result<List<ConferenceItem>>
    suspend fun getConferenceDetail(conferenceId: Int): Result<ConferenceDetail>
}

