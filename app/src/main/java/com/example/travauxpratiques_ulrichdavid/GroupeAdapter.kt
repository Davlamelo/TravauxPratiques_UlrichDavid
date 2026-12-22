
package com.example.travauxpratiques_ulrichdavid

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView

// Modèle représentant un groupe
data class Groupe(
    val code: String,
    val effectif: Int
)

// Adaptateur personnalisé
class GroupeAdapter(
    private val context: Context,
    private val groupes: List<Groupe>
) : BaseAdapter() {

    // ViewHolder : conserve les références des vues
    private data class Holder(
        val code: TextView,
        val effectif: TextView
    )

    // Nombre de groupes
    override fun getCount(): Int {
        return groupes.size
    }

    // Récupérer un groupe à une position donnée
    override fun getItem(position: Int): Groupe {
        return groupes[position]
    }

    // Identifiant de chaque ligne
    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    // Création et réutilisation des lignes
    override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup
    ): View {

        val row: View
        val holder: Holder

        if (convertView == null) {

            // Créer une nouvelle ligne
            row = LayoutInflater.from(context)
                .inflate(R.layout.item_groupe, parent, false)

            // Récupérer les composants
            holder = Holder(
                row.findViewById(R.id.txtCode),
                row.findViewById(R.id.txtEffectif)
            )

            // Stocker le ViewHolder
            row.tag = holder

        } else {

            // Réutiliser la ligne existante
            row = convertView
            holder = row.tag as Holder
        }

        // Récupérer les données du groupe
        val groupe = getItem(position)

        // Afficher les informations
        holder.code.text = groupe.code
        holder.effectif.text = "Effectif : ${groupe.effectif}"

        return row
    }
}
