
package com.example.finalproject_fall26.data.remote.model

data class PhotonResponse(
    val type: String?,
    val features: List<PhotonFeature>?
)

data class PhotonFeature(
    val type: String?,
    val properties: LocationProperties?,
    val geometry: LocationGeometry?
)

data class LocationProperties(
    val name: String?,
    val street: String?,
    val housenumber: String?,
    val postcode: String?,
    val city: String?,
    val district: String?,
    val state: String?,
    val country: String?,
    val countrycode: String?
)

data class LocationGeometry(
    val type: String?,
    val coordinates: List<Double>?
)

