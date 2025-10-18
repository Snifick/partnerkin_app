package com.test.partnerkinapp.data.model

import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ConferenceDetailResponse(
    @SerialName("error") val error: String? = null,
    @SerialName("data") val data: ConferenceDetail
)

@Immutable
@Serializable
data class ConferenceDetail(
    @SerialName("id") val id: Int,
    @SerialName("name") val name: String,
    @SerialName("format") val format: String,
    @SerialName("status") val status: String,
    @SerialName("status_title") val statusTitle: String,
    @SerialName("url") val url: String,
    @SerialName("image") val image: ImageData,
    @SerialName("rating") val rating: String? = null,
    @SerialName("start_date") val startDate: String,
    @SerialName("end_date") val endDate: String,
    @SerialName("oneday") val oneday: Int,
    @SerialName("custom_date") val customDate: String? = null,
    @SerialName("country_id") val countryId: Int,
    @SerialName("country") val country: String,
    @SerialName("city_id") val cityId: Int,
    @SerialName("city") val city: String,
    @SerialName("categories") val categories: List<Category>,
    @SerialName("type_id") val typeId: Int,
    @SerialName("type") val type: ConferenceType,
    @SerialName("register_url") val registerUrl: String? = null,
    @SerialName("about") val about: String? = null
)

