package com.example.pdm_diegoperez_labo6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.pdm_diegoperez_labo6.screens.MealScreen
import com.example.pdm_diegoperez_labo6.ui.theme.PDM_DiegoPerez_Labo6Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PDM_DiegoPerez_Labo6Theme {
                MealScreen()
            }
        }
    }
}
