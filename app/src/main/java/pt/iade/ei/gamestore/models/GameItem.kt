package pt.iade.ei.gamestore.models

import java.io.Serializable

data class GameItem(
    val id: Int,
    val nome: String,
    val descricao: String,
    var preco: Double,
    val imagem: Int
) : Serializable
