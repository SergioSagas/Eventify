package com.moviles.eventify.model

import com.google.gson.annotations.SerializedName

data class DniResponse (
    val success: Boolean,
    val message: String?,
    val data: PersonaDni?
)

data class PersonaDni (
    val nombres: String?,
    @SerializedName(value = "apellido_paterno", alternate = ["apellido-paterno", "apellidoPaterno"])
    val apellidoPaterno: String?,
    @SerializedName(value = "apellido_materno", alternate = ["apellido-materno", "apellidoMaterno"])
    val apellidoMaterno: String?
)