
package com.example.travauxpratiques_ulrichdavid

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.io.IOException

class Tp14Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(R.layout.activity_tp14)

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
        val nom = findViewById<EditText>(R.id.editNom)
        val note = findViewById<EditText>(R.id.editNote)

        val statut = findViewById<TextView>(R.id.txtStatut)

        val btnEnregistrer =
            findViewById<Button>(R.id.btnEnregistrer)

        val btnEffacer =
            findViewById<Button>(R.id.btnEffacer)

        // SharedPreferences
        val prefs = getSharedPreferences(
            "profil",
            MODE_PRIVATE
        )

        // RESTAURATION DU NOM
        nom.setText(
            prefs.getString("nom", "") ?: ""
        )

        // RESTAURATION DE LA NOTE
        try {

            if (fileList().contains("note.txt")) {

                val contenu = openFileInput("note.txt")
                    .bufferedReader()
                    .use { it.readText() }

                note.setText(contenu)
            }

        } catch (e: IOException) {

            statut.text = "Lecture impossible"
            Log.e("TP14", "Erreur de lecture", e)
        }

        // ENREGISTREMENT
        btnEnregistrer.setOnClickListener {

            try {

                // Écriture dans le fichier interne
                openFileOutput(
                    "note.txt",
                    MODE_PRIVATE
                ).bufferedWriter().use {
                    it.write(note.text.toString())
                }

                // Enregistrement du nom
                prefs.edit()
                    .putString("nom", nom.text.toString())
                    .apply()

                statut.text = "Enregistré"

            } catch (e: IOException) {

                statut.text = "Écriture impossible"
                Log.e("TP14", "Erreur d'écriture", e)
            }
        }

        // SUPPRESSION
        btnEffacer.setOnClickListener {

            if (
                fileList().contains("note.txt") &&
                !deleteFile("note.txt")
            ) {

                statut.text = "Effacement impossible"
                return@setOnClickListener
            }

            // Supprimer les préférences
            prefs.edit().clear().apply()

            // Vider les champs
            nom.text.clear()
            note.text.clear()

            statut.text = "Effacé"
        }
    }
}
