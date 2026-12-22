
package com.example.travauxpratiques_ulrichdavid

import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Tp08Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(R.layout.activity_tp08)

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

        // Récupération des composants
        val nom = findViewById<EditText>(R.id.editNom)
        val email = findViewById<EditText>(R.id.editEmail)
        val spinner = findViewById<Spinner>(R.id.spinnerFiliere)
        val modalite = findViewById<RadioGroup>(R.id.radioModalite)
        val conditions = findViewById<CheckBox>(R.id.checkConditions)

        // Liste des filières
        val filieres = listOf("CI 1", "CI 2", "CI 3")

        // Création de l'adaptateur
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            filieres
        )

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        spinner.adapter = adapter

        // Bouton Valider
        findViewById<Button>(R.id.btnValider).setOnClickListener {

            val n = nom.text.toString().trim()
            val e = email.text.toString().trim()

            // Vérification du nom
            if (n.isBlank()) {
                nom.error = "Nom obligatoire"
                nom.requestFocus()
                return@setOnClickListener
            }

            // Vérification de l'e-mail
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(e).matches()) {
                email.error = "E-mail invalide"
                email.requestFocus()
                return@setOnClickListener
            }

            // Vérification de la modalité et des conditions
            if (modalite.checkedRadioButtonId == -1 || !conditions.isChecked) {

                Toast.makeText(
                    this,
                    "Choisir une modalité et accepter les conditions",
                    Toast.LENGTH_LONG
                ).show()

                return@setOnClickListener
            }

            // Récupération de la modalité choisie
            val choix = findViewById<RadioButton>(
                modalite.checkedRadioButtonId
            ).text

            // Affichage du récapitulatif
            AlertDialog.Builder(this)
                .setTitle("Inscription validée")
                .setMessage(
                    "$n\n$e\n${spinner.selectedItem} — $choix"
                )
                .setPositiveButton("OK", null)
                .show()
        }
    }
}
