package com.test.partnerkinapp.domain.usecase

import com.test.partnerkinapp.data.model.ConferenceDetail
import com.test.partnerkinapp.domain.repository.ConferenceRepository
import com.test.partnerkinapp.domain.util.Result

class GetConferenceDetailUseCase(
    private val repository: ConferenceRepository
) {
    suspend operator fun invoke(conferenceId: Int): Result<ConferenceDetail> {
        return repository.getConferenceDetail(conferenceId)
    }
}

