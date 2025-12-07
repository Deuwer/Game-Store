package pt.iade.ei.gamestore.ui.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pt.iade.ei.gamestore.models.Game
import pt.iade.ei.gamestore.repository.GameRepository
import pt.iade.ei.gamestore.ui.components.BottomNavigationBar
import pt.iade.ei.gamestore.ui.components.GameCard
import pt.iade.ei.gamestore.ui.components.MainTopBar

@Composable
fun MainScreen(
    games: List<Game>,
    onGameClick: (Game) -> Unit
){
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        MainTopBar()

        Text(
            text = "Echo City",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier
                .padding(
                    horizontal = 16.dp,
                    vertical = 8.dp
                    )
        )

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp)
        ) {
            items(games){
                game ->
                GameCard(
                    game = game,
                    onclick = {
                        onGameClick(game)
                    }
                )
            }
        }

        BottomNavigationBar()
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview(){
    val jogos = GameRepository.getGames()
    MainScreen(
        jogos,
        onGameClick = {}
        )
}