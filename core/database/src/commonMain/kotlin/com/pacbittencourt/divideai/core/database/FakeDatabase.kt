package com.pacbittencourt.divideai.core.database

import com.pacbittencourt.divideai.core.database.model.ItemEntity
import com.pacbittencourt.divideai.core.database.model.PersonEntity
import com.pacbittencourt.divideai.core.database.model.SplitEntity

object FakeDatabase {
    val splits =
        mutableListOf(
            SplitEntity(0, title = "Bar do Meio"),
            SplitEntity(1, title = "Bar de Cima"),
        )
    val items =
        mutableListOf(
            ItemEntity(id = 0, name = "Batata Frita", price = 3990, splitId = 0),
            ItemEntity(id = 1, name = "Tilápia", price = 5990, splitId = 0),
            ItemEntity(id = 2, name = "Jiló Empanado", price = 4990, splitId = 1),
            ItemEntity(id = 3, name = "Cerveja", price = 9000, splitId = 0),
        )
    val people =
        mutableListOf(
            PersonEntity(id = 0, name = "Pedro", splitId = 0),
            PersonEntity(id = 1, name = "Ana", splitId = 0),
            PersonEntity(id = 2, name = "Felipe", splitId = 0),
            PersonEntity(id = 3, name = "João", splitId = 1),
        )
}