package com.example.nouveauprojet // Garde la ligne package qui est déjà en haut de ton fichier

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.app.Activity
import android.widget.Toast
import android.util.Log
class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

// Consigne 3 : récupération des références des composants
        val etNombre1 = findViewById<EditText>(R.id.etNombre1)
        val etNombre2 = findViewById<EditText>(R.id.etNombre2)
        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnSub = findViewById<Button>(R.id.btnSub)
        val btnMul = findViewById<Button>(R.id.btnMul)
        val btnDiv = findViewById<Button>(R.id.btnDiv)
        val btnPow = findViewById<Button>(R.id.btnPow)
        val tvResultat = findViewById<TextView>(R.id.tvResultat)

// Consigne 5 : éffectuer les calculs
        // Addition
        btnAdd.setOnClickListener {
            val nombre1 = etNombre1.text.toString().toDoubleOrNull()
            val nombre2 = etNombre2.text.toString().toDoubleOrNull()

            if (nombre1 != null && nombre2 != null) {
                val resultat = nombre1 + nombre2
                tvResultat.text = "Résultat : $resultat"
            } else {
                tvResultat.text = "Veuillez saisir les deux nombres"
            }
        }
        // Soustraction
        btnSub.setOnClickListener {
            val nombre1 = etNombre1.text.toString().toDoubleOrNull()
            val nombre2 = etNombre2.text.toString().toDoubleOrNull()

            if (nombre1 != null && nombre2 != null) {
                val resultat = nombre1 - nombre2
                tvResultat.text = "Résultat : $resultat"
            } else {
                tvResultat.text = "Veuillez saisir les deux nombres"
            }
        }

        // Multiplication
        btnMul.setOnClickListener {
            val nombre1 = etNombre1.text.toString().toDoubleOrNull()
            val nombre2 = etNombre2.text.toString().toDoubleOrNull()

            if (nombre1 != null && nombre2 != null) {
                val resultat = nombre1 * nombre2
                tvResultat.text = "Résultat : $resultat"
            } else {
                tvResultat.text = "Veuillez saisir les deux nombres"
            }
        }
// TP5 :
    // Consigne 2 :  Créer une branche feature-calculatrice pour ajouter une nouvelle fonctionnalité (par exemple,une opération de puissance)
        btnPow.setOnClickListener {
            val nombre1 = etNombre1.text.toString().toDoubleOrNull()
            val nombre2 = etNombre2.text.toString().toDoubleOrNull()

            if (nombre1 != null && nombre2 != null) {
                val resultat = Math.pow(nombre1, nombre2)
                tvResultat.text = "Résultat : $resultat"
            } else {
                tvResultat.text = "Veuillez saisir les deux nombres"
            }
        }
// Consigne 6 :  Afficher un message d’erreur avec un Toast si l’utilisateur tente une division par zéro.

// Consigne 4 : Introduire un bogue volontaire dans le code (par exemple, une division par zéro non gérée).
        // Division
        btnDiv.setOnClickListener {
            val nombre1 = etNombre1.text.toString().toDouble()
            val nombre2 = etNombre2.text.toString().toDouble()

            // Consigne 6 : Utiliser Log.d et Log.e pour afficher la valeur des variables dans Logcat à des étapes clés.
            Log.d("CALCULATRICE", "Nombre 1 = $nombre1")
            Log.d("CALCULATRICE", "Nombre 2 = $nombre2")

 // Consigne 7 : Corriger le bogue, valider avec un test unitaire, faire un commit de correction et fusionner la branche dans main.
            if (nombre2 == 0.0) {
                Toast.makeText(
                    this@MainActivity,
                    "Division par zéro impossible !",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                Log.e("CALCULATRICE", "Division effectuée avec nombre2 = $nombre2")
                val resultat = nombre1 / nombre2
                tvResultat.text = "Résultat : $resultat"
            }
        }


    }
}