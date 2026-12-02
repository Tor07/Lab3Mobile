package com.tor07.lab3mobile

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

/**
 * Адаптер списка рецептов.
 *
 * @param tips коллекция рецептов.
 * @param onTipClick обработчик нажатия на рецепт.
 */
class TipAdapter(
    private val tips: List<Tip>,
    private val onTipClick: (Tip) -> Unit
) : RecyclerView.Adapter<TipViewHolder>() {

    /**
     * Создаёт новую карточку рецепта.
     */
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TipViewHolder {

        val view = LayoutInflater
            .from(parent.context)
            .inflate(
                R.layout.item_layout,
                parent,
                false
            )

        return TipViewHolder(view)
    }

    /**
     * Заполняет карточку данными рецепта.
     */
    override fun onBindViewHolder(
        holder: TipViewHolder,
        position: Int
    ) {

        val tip = tips[position]
        val context = holder.itemView.context

        // Изображение блюда
        holder.recipeImage.setImageResource(
            tip.imageResId
        )

        // Номер дня
        holder.recipeDay.text = context.getString(
            R.string.day_format,
            tip.day
        )

        // Время приготовления
        holder.recipeCookingTime.text = context.getString(
            R.string.cooking_time_format,
            tip.cookingTimeMinutes
        )

        // Название рецепта
        holder.recipeTitle.setText(
            tip.titleResId
        )

        // Краткое описание
        holder.recipeShortDescription.setText(
            tip.shortDescriptionResId
        )

        // Обработчик нажатия на карточку
        holder.itemView.setOnClickListener {
            onTipClick(tip)
        }
    }

    /**
     * Возвращает количество рецептов.
     */
    override fun getItemCount(): Int {
        return tips.size
    }
}
