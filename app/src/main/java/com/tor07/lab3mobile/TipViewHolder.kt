package com.tor07.lab3mobile

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

/**
 * Хранит ссылки на элементы интерфейса карточки рецепта.
 */
class TipViewHolder(itemView: View) :
    RecyclerView.ViewHolder(itemView) {

    val recipeImage: ImageView =
        itemView.findViewById(R.id.recipeImage)

    val recipeDay: TextView =
        itemView.findViewById(R.id.recipeDay)

    val recipeCookingTime: TextView =
        itemView.findViewById(R.id.recipeCookingTime)

    val recipeTitle: TextView =
        itemView.findViewById(R.id.recipeTitle)

    val recipeShortDescription: TextView =
        itemView.findViewById(R.id.recipeShortDescription)
}
