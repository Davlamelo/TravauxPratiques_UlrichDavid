
package com.example.travauxpratiques_ulrichdavid

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ProfilActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(R.layout.activity_profil)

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

        // Récupération du nom transmis
        val nom = intent.getStringExtra("nom") ?: "Étudiant"

        // Affichage du nom
        val txt = findViewById<TextView>(R.id.txtBienvenue)

        txt.text = "Bienvenue, $nom"

        // Bouton Retour
        findViewById<Button>(R.id.btnRetour).setOnClickListener {
            finish()
        }
    }
}
