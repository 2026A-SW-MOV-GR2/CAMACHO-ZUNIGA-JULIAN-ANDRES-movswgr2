package com.epn.tallerMoviles.data.local.nosql

import com.epn.tallerMoviles.data.local.nosql.entity.ItemBox
import io.realm.kotlin.Realm
import io.realm.kotlin.RealmConfiguration

object ObjectBoxManager { // Lo dejamos con este nombre temporal para que tu MyApp no tire error

    private var realm: Realm? = null

    fun init() {
        if (realm == null) {
            val config = RealmConfiguration.Builder(schema = setOf(ItemBox::class))
                .name("taller_nosql.realm")
                .schemaVersion(1)
                .build()
            realm = Realm.open(config)
        }
    }

    fun getRealm(): Realm {
        return realm ?: throw IllegalStateException("Realm no ha sido inicializado.")
    }
}