
package com.example.travauxpratiques_ulrichdavid

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Tp13Activity : AppCompatActivity() {

    // Sauvegarder la progression
    override fun onSaveInstanceState(outState: Bundle) {

        val progress = findViewById<ProgressView>(
            R.id.progressView
        )

        outState.putInt("progression", progress.progression)

        super.onSaveInstanceState(outState)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(R.layout.activity_tp13)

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

        // Récupérer la vue personnalisée
        val progress = findViewById<ProgressView>(
            R.id.progressView
        )

        // Restaurer la progression
        progress.progression =
            savedInstanceState?.getInt("progression") ?: 0

        // Bouton Augmenter de 10 %
        findViewById<Button>(R.id.btnAugmenter)
            .setOnClickListener {

                progress.progression += 10
            }
    }
}
