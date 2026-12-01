package com.tor07.lab3mobile

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

/**
 * Модель данных рецепта на каждый день.
 */
data class Tip(
    // Номер дня
    val day: Int,

    // Название рецепта
    @param:StringRes
    @get:StringRes
    val titleResId: Int,

    // Изображение блюда
    @param:DrawableRes
    @get:DrawableRes
    val imageResId: Int,

    // Краткое описание
    @param:StringRes
    @get:StringRes
    val shortDescriptionResId: Int,

    // Список ингредиентов
    @param:StringRes
    @get:StringRes
    val ingredientsResId: Int,

    // Подробная инструкция приготовления
    @param:StringRes
    @get:StringRes
    val fullDescriptionResId: Int,

    // Время приготовления в минутах
    val cookingTimeMinutes: Int,

    // Количество порций
    val servings: Int
)
