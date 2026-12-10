package com.example.nouveauprojet // Garde la ligne package qui est déjà en haut de ton fichier

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.app.Activity
import android.widget.Toast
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
        // Division
        btnDiv.setOnClickListener {
            val nombre1 = etNombre1.text.toString().toDouble()
            val nombre2 = etNombre2.text.toString().toDouble()

            if (nombre2 == 0.0) {
                Toast.makeText(
                    this@MainActivity,
                    "Division par zéro impossible !",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                val resultat = nombre1 / nombre2
                tvResultat.text = "Résultat : $resultat"
            }
        }


    }
}