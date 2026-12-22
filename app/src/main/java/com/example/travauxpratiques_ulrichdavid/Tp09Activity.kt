
package com.example.travauxpratiques_ulrichdavid

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Tp09Activity : AppCompatActivity() {

    // Observer le cycle de vie
    override fun onStart() {
        super.onStart()
        Log.d("TP09", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("TP09", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("TP09", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("TP09", "onStop")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(R.layout.activity_tp09)

        // Gestion des barres système
        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main)
        ) { v, insets ->

            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            val padding =
                (24 * resources.displayMetrics.density).toInt()

            v.setPadding(
                systemBars.left + padding,
                systemBars.top + padding,
                systemBars.right + padding,
                systemBars.bottom + padding
            )

            insets
        }

        // Récupération des composants
        val edit = findViewById<EditText>(R.id.editNom)
        val btnOuvrir = findViewById<Button>(R.id.btnOuvrir)

        // Événement du bouton
        btnOuvrir.setOnClickListener {

            val nom = edit.text.toString().trim()

            // Vérification du nom
            if (nom.isEmpty()) {
                edit.error = "Nom obligatoire"
                return@setOnClickListener
            }

            // Création de l'Intent explicite
            val intention = Intent(
                this,
                ProfilActivity::class.java
            )

            // Transmission du nom
            intention.putExtra("nom", nom)

            // Ouverture du deuxième écran
            startActivity(intention)
        }
    }
}
