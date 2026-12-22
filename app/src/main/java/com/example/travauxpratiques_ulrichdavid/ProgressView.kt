
package com.example.travauxpratiques_ulrichdavid

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import kotlin.math.min

class ProgressView(context: Context, attrs: AttributeSet?) :
    View(context, attrs) {

    // Création du pinceau
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)

    // Propriété de progression
    var progression: Int = 0

        set(value) {
            field = value.coerceIn(0, 100)

            contentDescription = "Progression : $field %"

            // Demander à Android de redessiner la vue
            invalidate()
        }

    // Méthode de dessin
    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        // Densité de l'écran
        val density = resources.displayMetrics.density

        // Centre du cercle
        val cx = width / 2f
        val cy = height / 2f

        // Épaisseur du trait
        val stroke = 12f * density

        // Calcul du rayon
        val radius = (min(width, height) / 2f - stroke)
            .coerceAtLeast(0f)

        // Dessiner le cercle gris
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = stroke
        paint.color = Color.LTGRAY

        canvas.drawCircle(cx, cy, radius, paint)

        // Dessiner l'arc bleu
        paint.color = Color.rgb(6, 73, 140)

        canvas.drawArc(
            cx - radius,
            cy - radius,
            cx + radius,
            cy + radius,
            -90f,
            360f * progression / 100f,
            false,
            paint
        )

        // Afficher le pourcentage au centre
        paint.style = Paint.Style.FILL
        paint.textSize = 24f * resources.displayMetrics.scaledDensity
        paint.textAlign = Paint.Align.CENTER
        paint.color = Color.rgb(6, 73, 140)

        canvas.drawText(
            "$progression %",
            cx,
            cy - (paint.ascent() + paint.descent()) / 2f,
            paint
        )
    }
}
