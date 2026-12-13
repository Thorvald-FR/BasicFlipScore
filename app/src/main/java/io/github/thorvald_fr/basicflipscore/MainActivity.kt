package io.github.thorvald_fr.basicflipscore

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import io.github.thorvald_fr.basicflipscore.ui.ScoreScreen
import io.github.thorvald_fr.basicflipscore.ui.theme.Flip7ScoreTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: android.os.Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Flip7ScoreTheme {
                ScoreScreen()
            }
        }
    }
}
