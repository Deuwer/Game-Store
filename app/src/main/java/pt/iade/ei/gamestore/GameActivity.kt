package pt.iade.ei.gamestore

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Text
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

