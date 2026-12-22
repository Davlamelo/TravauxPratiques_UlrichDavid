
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

            val padding =
                (16 * resources.displayMetrics.density).toInt()

            v.setPadding(
                systemBars.left + padding,
                systemBars.top + padding,
                systemBars.right + padding,
                systemBars.bottom + padding
            )

            insets
        }

        // TP04
        findViewById<Button>(R.id.btnTp04).setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }

        // TP05
        findViewById<Button>(R.id.btnTp05).setOnClickListener {
            startActivity(Intent(this, Tp05Activity::class.java))
        }

        // TP07
        findViewById<Button>(R.id.btnTp07).setOnClickListener {
            startActivity(Intent(this, Tp07Activity::class.java))
        }

        // TP08
        findViewById<Button>(R.id.btnTp08).setOnClickListener {
            startActivity(Intent(this, Tp08Activity::class.java))
        }

        // TP09
        findViewById<Button>(R.id.btnTp09).setOnClickListener {
            startActivity(Intent(this, Tp09Activity::class.java))
        }

        // TP10
        findViewById<Button>(R.id.btnTp10).setOnClickListener {
            startActivity(Intent(this, Tp10Activity::class.java))
        }

        // TP11
        findViewById<Button>(R.id.btnTp11).setOnClickListener {
            startActivity(Intent(this, Tp11Activity::class.java))
        }

        // TP12
        findViewById<Button>(R.id.btnTp12).setOnClickListener {
            startActivity(Intent(this, Tp12Activity::class.java))
        }

        // Navigation vers le TP13
        findViewById<Button>(R.id.btnTp13).setOnClickListener {

            val intent = Intent(this, Tp13Activity::class.java)

            startActivity(intent)
        }
        // Navigation vers le TP14
        findViewById<Button>(R.id.btnTp14).setOnClickListener {

            val intent = Intent(this, Tp14Activity::class.java)

            startActivity(intent)
        }
    }
}
