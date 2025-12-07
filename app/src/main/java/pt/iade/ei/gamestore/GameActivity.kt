package pt.iade.ei.gamestore

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import pt.iade.ei.gamestore.models.Game
import pt.iade.ei.gamestore.ui.theme.GameStoreTheme
import pt.iade.ei.gamestore.ui.view.GameDetailScreen

class GameActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val game = intent.getSerializableExtra("game") as? Game

        setContent {
            GameStoreTheme {
                if(game != null){
                    GameDetailScreen(
                        game = game,
                        onBackClick = { finish()},
                        onItemClick = {}
                    )
                } else {
                    Text("Erro no carregamento do jogo")
                }
            }
        }
    }
}

