package pt.iade.ei.gamestore.ui.view

import android.R
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pt.iade.ei.gamestore.models.Game
import pt.iade.ei.gamestore.models.GameItem
import pt.iade.ei.gamestore.repository.GameRepository
import pt.iade.ei.gamestore.ui.components.GameDetailTopBar
import pt.iade.ei.gamestore.ui.components.GameItemBottomSheet
import pt.iade.ei.gamestore.ui.components.GameItemRow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameDetailScreen(
    game: Game,
    onBackClick: () -> Unit,
    onFavoriteClick: () -> Unit = {},
    onItemClick: (GameItem) -> Unit
){
    val contexto = LocalContext.current
    var selectItem by remember { mutableStateOf<GameItem?>(null) }

    Column(
        modifier = Modifier.fillMaxSize()
    ){
        GameDetailTopBar(
            gameName = game.nome,
            onBackClick = onBackClick,
            onFavoriteClick = onFavoriteClick
        )

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                ) {
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .size(140.dp)
                    ) {
                        Image(
                            painter = painterResource(game.imagem),
                            contentDescription = game.nome,
                            contentScale = ContentScale.Crop
                        )
                    }

                    Spacer(
                        modifier = Modifier.width(16.dp)
                    )

                    Text(
                        text = game.descricao,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.align(Alignment.CenterVertically)
                    )
                }
            }

            item {
                Text(
                    text = "Purchasable Items",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(top = 16.dp)
                )
            }

            items(game.itens){
                item  ->
                GameItemRow(
                    item = item,
                    onClick = { selectItem = item}
                )
            }
        }
    }
    if (selectItem != null) {
        val item = selectItem!!

        GameItemBottomSheet(
            item = item,
            onDismissRequest = {selectItem = null},
            onBuyConfirmed = {
                Toast.makeText(
                    contexto,
                    "Comprou o item ${item.nome} por $${item.preco}",
                    Toast.LENGTH_SHORT
                ).show()
                selectItem = null
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GameDetailScreenPreview(){
    val jogo = GameRepository.getGames().first()

    GameDetailScreen(
        game = jogo,
        onBackClick = {},
        onFavoriteClick = {},
        onItemClick = {}
    )
}