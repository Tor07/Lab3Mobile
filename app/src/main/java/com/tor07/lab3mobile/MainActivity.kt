package com.tor07.lab3mobile

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

/**
 * Главный экран приложения.
 * Отображает список из 30 рецептов.
 */
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        // Обозначение заголовка для служб доступности
        ViewCompat.setAccessibilityHeading(
            findViewById(R.id.mainTitle),
            true
        )

        // Настройка системных отступов
        setupWindowInsets()

        // Настройка списка рецептов
        setupRecyclerView()
    }

    /**
     * Учитывает системные панели Android.
     */
    private fun setupWindowInsets() {

        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main)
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
     * Инициализирует RecyclerView.
     */
    private fun setupRecyclerView() {

        val recyclerView =
            findViewById<RecyclerView>(
                R.id.recipeRecyclerView
            )

        // Получение данных из репозитория
        val tips = TipRepository.getTips()

        // Вертикальная прокрутка списка
        recyclerView.layoutManager =
            LinearLayoutManager(
                this,
                LinearLayoutManager.VERTICAL,
                false
            )

        // Подключение адаптера
        recyclerView.adapter = TipAdapter(tips) { tip ->
            openRecipeDetail(tip)
        }

        // Оптимизация работы RecyclerView
        recyclerView.setHasFixedSize(true)
    }

    /**
     * Открывает экран подробного рецепта.
     *
     * @param tip выбранный пользователем рецепт.
     */
    private fun openRecipeDetail(tip: Tip) {

        val intent = Intent(
            this,
            RecipeDetailActivity::class.java
        )

        // Передача номера выбранного рецепта
        intent.putExtra(
            RecipeDetailActivity.EXTRA_RECIPE_DAY,
            tip.day
        )

        // Запуск экрана подробного рецепта
        startActivity(intent)
    }
}
