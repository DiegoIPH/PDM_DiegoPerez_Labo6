package com.example.pdm_diegoperez_labo6.data.api.Meals

import com.example.pdm_diegoperez_labo6.data.model.Meal
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MealResponseDto(
    val meals: List<MealDto>?
)

@Serializable
data class MealDto(
    @SerialName("idMeal") val idMeal: String,
    @SerialName("strMeal") val strMeal: String,
    @SerialName("strCategory") val strCategory: String?,
    @SerialName("strArea") val strArea: String?,
    @SerialName("strMealThumb") val strMealThumb: String?
)

fun MealDto.toModel(): Meal {
    return Meal(
        id = idMeal,
        name = strMeal,
        category = strCategory ?: "Sin categoría",
        area = strArea ?: "Origen desconocido",
        imageUrl = strMealThumb ?: ""
    )
}