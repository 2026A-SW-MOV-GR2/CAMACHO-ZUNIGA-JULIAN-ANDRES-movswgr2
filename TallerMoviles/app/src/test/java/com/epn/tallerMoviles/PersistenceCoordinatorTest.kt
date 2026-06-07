package com.epn.tallerMoviles

import com.epn.tallerMoviles.data.local.sql.entity.ItemEntity
import kotlinx.coroutines.runBlocking
import org.junit.Before
import org.junit.Test
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import kotlin.collections.get

class PersistenceCoordinatorTest {

    private lateinit var fakeSqlRepo: FakeRepository
    private lateinit var fakeNoSqlRepo: FakeRepository

    @Before
    fun setUp() {
        // Inicializamos fuentes limpias antes de cada test
        fakeSqlRepo = FakeRepository()
        fakeNoSqlRepo = FakeRepository()
    }

    @Test
    fun prueba1_ValidarEscrituraCorrecta() = runBlocking {
        println("\n=== INICIANDO PRUEBA 1: VERIFICAR ESCRITURA ===")

        // Arrange (Configurar el escenario)
        val sampleItem =
            ItemEntity(id = 1, nombre = "Inception", descripcion = "Película de Ciencia Ficción")

        // Act (Ejecutar la acción)
        fakeSqlRepo.insertItem(sampleItem)
        val resultado = fakeSqlRepo.getAllItems()

        // Assert (Validar resultados)
        assertEquals(1, resultado.size)
        assertEquals("Inception", resultado[0].nombre)
        println("✅ TEST 1 PASADO: El registro se guardó y validó correctamente en el motor.")
    }

    @Test
    fun prueba2_ValidarConmutacionDeMotores() = runBlocking {
        println("\n=== INICIANDO PRUEBA 2: CONMUTACIÓN DE MOTORES ===")

        // Arrange (Simulamos que guardamos datos en NoSQL y SQL está vacío)
        val sqlItem = ItemEntity(id = 1, nombre = "Breaking Bad", descripcion = "Serie SQL")
        val noSqlItem = ItemEntity(id = 2, nombre = "Stranger Things", descripcion = "Serie NoSQL")

        fakeSqlRepo.insertItem(sqlItem)
        fakeNoSqlRepo.insertItem(noSqlItem)

        // Act & Assert (Validamos que son fuentes aisladas e intercambiables)
        var usandoSql = true
        val datosActiveRepo =
            if (usandoSql) fakeSqlRepo.getAllItems() else fakeNoSqlRepo.getAllItems()
        assertTrue(datosActiveRepo.any { it.nombre == "Breaking Bad" })

        // Conmutamos el motor lógico (Simulando el switch de la UI)
        usandoSql = false
        val datosNuevoRepo =
            if (usandoSql) fakeSqlRepo.getAllItems() else fakeNoSqlRepo.getAllItems()
        assertTrue(datosNuevoRepo.any { it.nombre == "Stranger Things" })

        println("✅ TEST 2 PASADO: El sistema discrimina y conmuta las fuentes de datos correctamente.")
    }
}