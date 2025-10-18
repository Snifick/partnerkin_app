package com.test.partnerkinapp.data.model

import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ConferencesResponse(
    @SerialName("error") val error: String? = null,
    @SerialName("data") val data: ConferencesData
)

@Serializable
data class ConferencesData(
    @SerialName("counts") val counts: Int,
    @SerialName("pagination") val pagination: Pagination,
    @SerialName("result") val result: List<ConferenceItem>
)

@Serializable
data class Pagination(
    @SerialName("page_size") val pageSize: Int,
    @SerialName("current_page") val currentPage: Int
)

@Immutable
@Serializable
data class ConferenceItem(
    @SerialName("view_type") val viewType: Int,
    @SerialName("conference") val conference: Conference
)

@Immutable
@Serializable
data class Conference(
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
    @SerialName("type") val type: ConferenceType
)

@Immutable
@Serializable
data class ImageData(
    @SerialName("id") val id: String,
    @SerialName("url") val url: String,
    @SerialName("preview") val preview: String,
    @SerialName("placeholder_color") val placeholderColor: String? = null,
    @SerialName("width") val width: Int,
    @SerialName("height") val height: Int
)

@Immutable
@Serializable
data class Category(
    @SerialName("id") val id: Int,
    @SerialName("name") val name: String,
    @SerialName("url") val url: String
)

@Immutable
@Serializable
data class ConferenceType(
    @SerialName("id") val id: Int,
    @SerialName("name") val name: String
)

