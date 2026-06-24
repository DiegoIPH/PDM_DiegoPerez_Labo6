package com.example.pdm_diegoperez_labo6.data.repository

import com.example.pdm_diegoperez_labo6.data.model.Meal

interface MealRepository {
    suspend fun getMeals(): Result<List<Meal>>
}