
package com.example.travauxpratiques_ulrichdavid

import android.os.Bundle
import android.widget.ListView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Tp10Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(R.layout.activity_tp10)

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

        // Création de la liste des groupes
        val groupes = listOf(
            Groupe("CI 1", 28),
            Groupe("CI 2", 26),
            Groupe("CI 3", 24)
        )

        // Récupération de la ListView
        val liste = findViewById<ListView>(R.id.groupesView)

        // Création de l'adaptateur personnalisé
        val adapter = GroupeAdapter(this, groupes)

        // Association de l'adaptateur à la ListView
        liste.adapter = adapter

        // Gestion du clic sur une ligne
        liste.setOnItemClickListener { _, _, position, _ ->

            val groupe = adapter.getItem(position)

            Toast.makeText(
                this,
                "Groupe ${groupe.code}",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
