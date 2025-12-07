package pt.iade.ei.gamestore.repository

import pt.iade.ei.gamestore.R
import pt.iade.ei.gamestore.models.Game
import pt.iade.ei.gamestore.models.GameItem

object GameRepository {

    fun getGames(): List<Game> {

        val dbzItems = listOf(
            GameItem(
                1,
                "Trunks - The Warrior of Hope",
                "Viva a luta mais feroz da vida do Trunks num mundo desesperador nesta Nova Saga da História!",
                19.99,
                R.drawable.dbztrunksdlc
            ),
            GameItem(
                2,
                "Bardock - Alone Against Fate",
                "Vivencie a história do pai de Goku, Bardock, que lutou sozinho contra o destino dele nesta Nova Saga da História!",
                19.99,
                R.drawable.dbzkakarotbardockdlc
            ),
            GameItem(
                3,
                "DAIMA: Adventure Through the Demon Realm Part 1",
                "Descobre o mundo do Dragon Ball Daima, recontando a série de anime do Dragon Ball Daima!",
                19.99,
                R.drawable.dbzkakarotdaimaedition
            )
        )

        val simsItems = listOf(
            GameItem(
                1,
                "Pacote de Expansão Novas Aventuras",
                "Liberte-se da vida cotidiana com atividades ousadas e Escapadas neste pacote de expansão. Cultive o espírito da brincadeira na infância.",
                39.99,
                R.drawable.sims4novasaventuras
            ),
            GameItem(
                2,
                "Pacote de Expansão Natureza Encantada",
                "Viva em meio à magia da natureza neste pacote de expansão. Adote um estilo de vida livre.",
                39.99,
                R.drawable.sims4naturezaencantada
            ),
            GameItem(
                3,
                "Pack de Expansión Ocio y Negocio",
                "Crea arte ponible con la nueva habilidad de tatuar e incluso gana simoleones por ello. O crea piezas funcionales con la nueva habilidad Cerámica y cobra por las lecciones a medida que mejoras.",
                39.99,
                R.drawable.sims4ocioynegocio
            )
        )

        val xenobladeItems = listOf(
            GameItem(
                1,
                "Conteúdo Extra - Parte 1",
                "Uma coleção de itens úteis. Variações de cores para roupas existentes.",
                10.99,
                R.drawable.xenobladedlcwave1
                ),
            GameItem(
                2,
                "Conteúdo Extra - Parte 2",
                "Desafie o modo Batalha contra inimigos difíceis. Um novo personagem herói e missões que o acompanhem.",
                10.99,
                R.drawable.xenobladedlcwave2
            ),
            GameItem(
                3,
                "Conteúdo Extra - Parte 3",
                "Desafie o modo Batalha contra inimigos difíceis. Novas roupas de personagens.",
                10.99,
                R.drawable.xenobladedlcwave3
            )
        )

        val dbz = Game(
            1,
            "Dragon BalL Z: Kakarot",
            "RPG de ação em terceira pessoa que recriar a história de Dragon Ball a partir da perspectiva dos guerreiros Z, focando em Goku.",
            R.drawable.dbzkakarot,
            dbzItems
        )

        val sims = Game(
            2,
            "The Sims 4",
            "Jogo de simulação de vida onde os jogadores criam e controlam personagens virtuais, para construir casas, ter carreiras e viver aventuras.",
            R.drawable.thesims4,
            simsItems
        )

        val xenoblade = Game(
            3,
            "Xenoblade Chronicles 3",
            "RPG de ação que se passa em Aionios, um mundo em guerra eterna entre as nações de Keves e Agnus.",
            R.drawable.xenobladechronicles3,
            xenobladeItems
        )

        return listOf(dbz, sims, xenoblade)
    }
}