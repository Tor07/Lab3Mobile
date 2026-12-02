package com.tor07.lab3mobile

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

/**
 * Экран подробной информации о выбранном рецепте.
 */
class RecipeDetailActivity : AppCompatActivity() {

    companion object {

        // Ключ для передачи номера дня через Intent
        const val EXTRA_RECIPE_DAY = "extra_recipe_day"

        // Значение для отсутствующего номера дня
        private const val INVALID_DAY = -1
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_recipe_detail)
        // Обозначение заголовков для служб доступности
        ViewCompat.setAccessibilityHeading(
            findViewById(R.id.detailRecipeTitle),
            true
        )

        ViewCompat.setAccessibilityHeading(
            findViewById(R.id.detailIngredientsTitle),
            true
        )

        ViewCompat.setAccessibilityHeading(
            findViewById(R.id.detailInstructionsTitle),
            true
        )

        // Настройка системных отступов
        setupWindowInsets()

        // Настройка панели навигации
        setupToolbar()

        // Получение номера выбранного рецепта
        val day = intent.getIntExtra(
            EXTRA_RECIPE_DAY,
            INVALID_DAY
        )

        // Поиск рецепта в репозитории
        val tip = TipRepository.getTipByDay(day)

        // Проверка существования рецепта
        if (tip == null) {
            Toast.makeText(
                this,
                R.string.recipe_not_found,
                Toast.LENGTH_SHORT
            ).show()

            finish()
            return
        }

        // Отображение данных рецепта
        displayRecipe(tip)
    }

    /**
     * Учитывает системные панели Android.
     */
    private fun setupWindowInsets() {

        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.detailRoot)
        ) { view, insets ->

            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            view.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }
    }

    /**
     * Настраивает кнопку возврата.
     */
    private fun setupToolbar() {

        val toolbar = findViewById<MaterialToolbar>(
            R.id.detailToolbar
        )

        toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    /**
     * Заполняет интерфейс данными рецепта.
     */
    private fun displayRecipe(tip: Tip) {

        val image = findViewById<ImageView>(
            R.id.detailImage
        )

        val day = findViewById<TextView>(
            R.id.detailDay
        )

        val title = findViewById<TextView>(
            R.id.detailRecipeTitle
        )

        val shortDescription = findViewById<TextView>(
            R.id.detailShortDescription
        )

        val cookingTime = findViewById<TextView>(
            R.id.detailCookingTime
        )

        val servings = findViewById<TextView>(
            R.id.detailServings
        )

        val ingredients = findViewById<TextView>(
            R.id.detailIngredients
        )

        val instructions = findViewById<TextView>(
            R.id.detailInstructions
        )

        val chillingNote = findViewById<TextView>(
            R.id.detailChillingNote
        )

        // Фотография блюда
        image.setImageResource(tip.imageResId)

        // Описание изображения для TalkBack
        image.contentDescription = getString(
            R.string.recipe_image_description,
            getString(tip.titleResId)
        )

        // Номер дня
        day.text = getString(
            R.string.day_format,
            tip.day
        )

        // Название блюда
        title.setText(tip.titleResId)

        // Краткое описание
        shortDescription.setText(
            tip.shortDescriptionResId
        )

        // Время приготовления
        cookingTime.text = getString(
            R.string.cooking_time_format,
            tip.cookingTimeMinutes
        )

        // Количество порций с учётом локализации
        servings.text = resources.getQuantityString(
            R.plurals.servings_format,
            tip.servings,
            tip.servings
        )

        // Ингредиенты
        ingredients.setText(
            tip.ingredientsResId
        )

        // Пошаговая инструкция
        instructions.setText(
            tip.fullDescriptionResId
        )

        // Для тирамису требуется охлаждение
        chillingNote.visibility =
            if (tip.day == 30) {
                View.VISIBLE
            } else {
                View.GONE
            }
    }
}
