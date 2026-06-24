package com.example.pdm_diegoperez_labo6.data.repository

import com.example.pdm_diegoperez_labo6.data.api.KtorClient
import com.example.pdm_diegoperez_labo6.data.api.Meals.MealResponseDto
import com.example.pdm_diegoperez_labo6.data.api.Meals.toModel
import com.example.pdm_diegoperez_labo6.data.model.Meal
import io.ktor.client.call.body
import io.ktor.client.request.get

class MealRepositoryImpl : MealRepository {
    override suspend fun getMeals(): Result<List<Meal>> {
        return try {
            val response = KtorClient.client
                .get("https://www.themealdb.com/api/json/v1/1/search.php?s=")
                .body<MealResponseDto>()

            val mealList = response.meals?.map { it.toModel() } ?: emptyList()
            Result.success(mealList)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}