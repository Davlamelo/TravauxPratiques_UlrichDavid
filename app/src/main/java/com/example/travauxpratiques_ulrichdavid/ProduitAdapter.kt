
package com.example.travauxpratiques_ulrichdavid

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// Modèle représentant un produit
data class Produit(
    val id: Int,
    val nom: String,
    val prix: Double
)

// Adaptateur personnalisé
class ProduitAdapter(
    private val produits: List<Produit>,
    private val onClick: (Produit) -> Unit
) : RecyclerView.Adapter<ProduitAdapter.ProduitHolder>() {

    // ViewHolder
    class ProduitHolder(view: View) :
        RecyclerView.ViewHolder(view) {

        val nom: TextView = view.findViewById(R.id.txtNom)
        val prix: TextView = view.findViewById(R.id.txtPrix)
    }

    // Création de la ligne
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProduitHolder {

        val vue = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_produit, parent, false)

        return ProduitHolder(vue)
    }

    // Association des données
    override fun onBindViewHolder(
        holder: ProduitHolder,
        position: Int
    ) {

        val produit = produits[position]

        holder.nom.text = produit.nom
        holder.prix.text = "${produit.prix} DH"

        holder.itemView.setOnClickListener {
            onClick(produit)
        }
    }

    // Nombre de produits
    override fun getItemCount(): Int {
        return produits.size
    }
}
