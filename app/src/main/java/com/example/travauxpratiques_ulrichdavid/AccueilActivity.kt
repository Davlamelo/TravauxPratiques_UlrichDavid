
package com.example.travauxpratiques_ulrichdavid

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AccueilActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(R.layout.activity_accueil)

        // Gestion des barres système
        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main)
        ) { v, insets ->

            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            val padding = (16 * resources.displayMetrics.density).toInt()

            v.setPadding(
                systemBars.left + padding,
                systemBars.top + padding,
                systemBars.right + padding,
                systemBars.bottom + padding
            )

            insets
        }

        // Navigation vers le TP04
        findViewById<Button>(R.id.btnTp04).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        // Navigation vers le TP05
        findViewById<Button>(R.id.btnTp05).setOnClickListener {
            val intent = Intent(this, Tp05Activity::class.java)
            startActivity(intent)
        }

        // Navigation vers le TP07
        findViewById<Button>(R.id.btnTp07).setOnClickListener {
            val intent = Intent(this, Tp07Activity::class.java)
            startActivity(intent)
        }

        // Navigation vers le TP08
        findViewById<Button>(R.id.btnTp08).setOnClickListener {
            val intent = Intent(this, Tp08Activity::class.java)
            startActivity(intent)
        }

        // Navigation vers le TP09
        findViewById<Button>(R.id.btnTp09).setOnClickListener {
            val intent = Intent(this, Tp09Activity::class.java)
            startActivity(intent)
        }

        // Navigation vers le TP10
        findViewById<Button>(R.id.btnTp10).setOnClickListener {
            val intent = Intent(this, Tp10Activity::class.java)
            startActivity(intent)
        }
    }
}
