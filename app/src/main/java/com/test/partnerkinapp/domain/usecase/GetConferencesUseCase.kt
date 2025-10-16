package com.test.partnerkinapp.domain.usecase

import com.test.partnerkinapp.data.model.ConferenceItem
import com.test.partnerkinapp.domain.repository.ConferenceRepository
import com.test.partnerkinapp.domain.util.Result

class GetConferencesUseCase(
    private val repository: ConferenceRepository
) {
    suspend operator fun invoke(page: Int = 1): Result<List<ConferenceItem>> {
        return repository.getConferences(page)
    }
}

