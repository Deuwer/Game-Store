package pt.iade.ei.gamestore.models

import java.io.Serializable


data class Game(
    val id: Int,
    val nome: String,
    val descricao: String,
    val imagem: Int,
    val itens: List<GameItem>
) : Serializable
