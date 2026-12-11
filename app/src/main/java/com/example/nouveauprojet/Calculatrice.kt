package com.example.nouveauprojet

// Consigne 7 :  Corriger le bogue, valider avec un test unitaire, faire un commit de correction et fusionner la branche dans main
class Calculatrice {

    fun diviser(nombre1: Double, nombre2: Double): Double? {
        if (nombre2 == 0.0) {
            return null
        }
        return nombre1 / nombre2
    }
}