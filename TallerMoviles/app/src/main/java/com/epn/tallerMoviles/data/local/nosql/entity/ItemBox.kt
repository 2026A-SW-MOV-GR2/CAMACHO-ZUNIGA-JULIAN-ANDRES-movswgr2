package com.epn.tallerMoviles.data.local.nosql.entity

import io.realm.kotlin.types.RealmObject
import io.realm.kotlin.types.annotations.PrimaryKey

// En Realm, solo heredas de RealmObject y usas @PrimaryKey de forma nativa
class ItemBox : RealmObject {
    @PrimaryKey
    var id: Long = 0
    var nombre: String = ""
    var descripcion: String = ""
}