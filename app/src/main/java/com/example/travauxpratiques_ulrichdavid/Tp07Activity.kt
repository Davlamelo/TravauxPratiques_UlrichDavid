
package com.example.travauxpratiques_ulrichdavid

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Tp07Activity : AppCompatActivity() {

    // Variable du compteur
    private var compteur = 0

    // Sauvegarder le compteur
    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt("score", compteur)
        super.onSaveInstanceState(outState)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(R.layout.activity_tp07)

        // Gestion des barres système
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->

            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            val padding = (24 * resources.displayMetrics.density).toInt()

            v.setPadding(
                systemBars.left + padding,
                systemBars.top + padding,
                systemBars.right + padding,
                systemBars.bottom + padding
            )

            insets
        }

        // Récupérer les composants
        val txt = findViewById<TextView>(R.id.txtCompteur)
        val plus = findViewById<Button>(R.id.btnPlus)
        val moins = findViewById<Button>(R.id.btnMoins)
        val reset = findViewById<Button>(R.id.btnReset)

        // Restaurer la valeur après rotation
        compteur = savedInstanceState?.getInt("score") ?: 0
        txt.text = compteur.toString()

        // Clic simple : +1
        plus.setOnClickListener {
            compteur++
            txt.text = compteur.toString()
        }

        // Appui long : +10
        plus.setOnLongClickListener {
            compteur += 10
            txt.text = compteur.toString()
            true
        }

        // Décrémentation sans passer sous zéro
        moins.setOnClickListener {
            compteur = (compteur - 1).coerceAtLeast(0)
            txt.text = compteur.toString()
        }

        // Réinitialisation
        reset.setOnClickListener {
            compteur = 0
            txt.text = compteur.toString()

            Toast.makeText(
                this,
                "Compteur réinitialisé",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
