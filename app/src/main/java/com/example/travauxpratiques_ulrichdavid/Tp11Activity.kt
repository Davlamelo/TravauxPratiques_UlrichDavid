
package com.example.travauxpratiques_ulrichdavid

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.LinearLayoutManager

class Tp11Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(R.layout.activity_tp11)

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

        // Création de la liste des produits
        val produits = listOf(
            Produit(1, "Clavier", 150.0),
            Produit(2, "Souris", 80.0),
            Produit(3, "Écran", 1200.0),
            Produit(4, "Casque", 200.0),
            Produit(5, "Webcam", 350.0),
            Produit(6, "Microphone", 450.0)
        )

        // Récupération de RecyclerView
        val recycler = findViewById<RecyclerView>(
            R.id.produitsView
        )

        // Définir la disposition verticale
        recycler.layoutManager = LinearLayoutManager(this)

        // Associer l'adaptateur
        recycler.adapter = ProduitAdapter(produits) { produit ->

            Toast.makeText(
                this,
                "${produit.nom} : ${produit.prix} DH",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
