package com.tor07.lab3mobile

import android.os.Bundle
import android.widget.Toast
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

        // Обработка системных отступов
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

        // Настройка списка рецептов
        setupRecyclerView()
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

            // Временная проверка обработки нажатия
            Toast.makeText(
                this,
                getString(tip.titleResId),
                Toast.LENGTH_SHORT
            ).show()
        }

        // Размер RecyclerView не зависит
        // от содержимого отдельных карточек
        recyclerView.setHasFixedSize(true)
    }
}
