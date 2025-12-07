package pt.iade.ei.gamestore.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pt.iade.ei.gamestore.R
import pt.iade.ei.gamestore.models.GameItem
import pt.iade.ei.gamestore.ui.theme.GameStoreTheme


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameItemBottomSheet(
    item: GameItem,
    onDismissRequest: () -> Unit,
    onBuyConfirmed: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true
    )


    ModalBottomSheet(
        sheetState = sheetState,
        onDismissRequest = {
            onDismissRequest()
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = item.nome,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Card(
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.size(100.dp)
                ) {
                    Image(
                        painter = painterResource(item.imagem),
                        contentDescription = item.nome,
                        contentScale = ContentScale.Crop
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Text(
                    text = item.descricao,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 3
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Spacer(modifier = Modifier.weight(1f))

                Text(
                    text = "$${item.preco}",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.padding(horizontal = 8.dp))

                Button(
                    onClick = {
                            onDismissRequest()
                            onBuyConfirmed()
                    }
                ) {
                    Text("Buy with 1-click")
                }
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
fun GameItemBottomSheetPreview(){
    val itemFalso = GameItem(
        1,
        "Conteúdo Extra - Parte 1",
        "Uma coleção de itens úteis. Variações de cores para roupas existentes.",
        10.99,
        R.drawable.xenobladedlcwave1
    )
    GameStoreTheme {
        GameItemBottomSheet(
            itemFalso,
            onDismissRequest = {},
            onBuyConfirmed = {}
        )
    }
}
