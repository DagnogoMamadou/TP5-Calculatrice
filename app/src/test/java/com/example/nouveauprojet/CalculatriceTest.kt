package com.example.nouveauprojet

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

// Consigne 7 :  Corriger le bogue, valider avec un test unitaire, faire un commit de correction et fusionner la branche dans main
class CalculatriceTest {

    private val calculatrice = Calculatrice()

    @Test
    fun divisionNormale() {
        assertEquals(5.0, calculatrice.diviser(10.0, 2.0)!!, 0.0001)
    }

    @Test
    fun divisionParZero() {
        assertNull(calculatrice.diviser(10.0, 0.0))
    }
}