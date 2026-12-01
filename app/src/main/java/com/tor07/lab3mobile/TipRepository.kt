package com.tor07.lab3mobile

/**
 * Репозиторий рецептов.
 * Содержит коллекцию из 30 рецептов на каждый день.
 */
object TipRepository {

    private val tips: List<Tip> = listOf(

        // День 1. Овсяная каша с ягодами
        Tip(
            1,
            R.string.recipe_01_title,
            R.drawable.recipe_01,
            R.string.recipe_01_short,
            R.string.recipe_01_ingredients,
            R.string.recipe_01_full,
            15, 2
        ),

        // День 2. Паста карбонара
        Tip(
            2,
            R.string.recipe_02_title,
            R.drawable.recipe_02,
            R.string.recipe_02_short,
            R.string.recipe_02_ingredients,
            R.string.recipe_02_full,
            25, 2
        ),

        // День 3. Греческий салат
        Tip(
            3,
            R.string.recipe_03_title,
            R.drawable.recipe_03,
            R.string.recipe_03_short,
            R.string.recipe_03_ingredients,
            R.string.recipe_03_full,
            15, 2
        ),

        // День 4. Омлет с овощами
        Tip(
            4,
            R.string.recipe_04_title,
            R.drawable.recipe_04,
            R.string.recipe_04_short,
            R.string.recipe_04_ingredients,
            R.string.recipe_04_full,
            15, 2
        ),

        // День 5. Курица терияки
        Tip(
            5,
            R.string.recipe_05_title,
            R.drawable.recipe_05,
            R.string.recipe_05_short,
            R.string.recipe_05_ingredients,
            R.string.recipe_05_full,
            30, 2
        ),

        // День 6. Сырники
        Tip(
            6,
            R.string.recipe_06_title,
            R.drawable.recipe_06,
            R.string.recipe_06_short,
            R.string.recipe_06_ingredients,
            R.string.recipe_06_full,
            25, 2
        ),

        // День 7. Борщ
        Tip(
            7,
            R.string.recipe_07_title,
            R.drawable.recipe_07,
            R.string.recipe_07_short,
            R.string.recipe_07_ingredients,
            R.string.recipe_07_full,
            90, 4
        ),

        // День 8. Салат Цезарь
        Tip(
            8,
            R.string.recipe_08_title,
            R.drawable.recipe_08,
            R.string.recipe_08_short,
            R.string.recipe_08_ingredients,
            R.string.recipe_08_full,
            30, 2
        ),

        // День 9. Пицца Маргарита
        Tip(
            9,
            R.string.recipe_09_title,
            R.drawable.recipe_09,
            R.string.recipe_09_short,
            R.string.recipe_09_ingredients,
            R.string.recipe_09_full,
            60, 2
        ),

        // День 10. Грибной крем-суп
        Tip(
            10,
            R.string.recipe_10_title,
            R.drawable.recipe_10,
            R.string.recipe_10_short,
            R.string.recipe_10_ingredients,
            R.string.recipe_10_full,
            35, 4
        ),

        // День 11. Блины
        Tip(
            11,
            R.string.recipe_11_title,
            R.drawable.recipe_11,
            R.string.recipe_11_short,
            R.string.recipe_11_ingredients,
            R.string.recipe_11_full,
            30, 4
        ),

        // День 12. Лосось с овощами
        Tip(
            12,
            R.string.recipe_12_title,
            R.drawable.recipe_12,
            R.string.recipe_12_short,
            R.string.recipe_12_ingredients,
            R.string.recipe_12_full,
            35, 2
        ),

        // День 13. Ризотто с грибами
        Tip(
            13,
            R.string.recipe_13_title,
            R.drawable.recipe_13,
            R.string.recipe_13_short,
            R.string.recipe_13_ingredients,
            R.string.recipe_13_full,
            40, 2
        ),

        // День 14. Шакшука
        Tip(
            14,
            R.string.recipe_14_title,
            R.drawable.recipe_14,
            R.string.recipe_14_short,
            R.string.recipe_14_ingredients,
            R.string.recipe_14_full,
            25, 2
        ),

        // День 15. Плов с курицей
        Tip(
            15,
            R.string.recipe_15_title,
            R.drawable.recipe_15,
            R.string.recipe_15_short,
            R.string.recipe_15_ingredients,
            R.string.recipe_15_full,
            60, 4
        ),

        // День 16. Тыквенный крем-суп
        Tip(
            16,
            R.string.recipe_16_title,
            R.drawable.recipe_16,
            R.string.recipe_16_short,
            R.string.recipe_16_ingredients,
            R.string.recipe_16_full,
            35, 4
        ),

        // День 17. Авокадо-тост
        Tip(
            17,
            R.string.recipe_17_title,
            R.drawable.recipe_17,
            R.string.recipe_17_short,
            R.string.recipe_17_ingredients,
            R.string.recipe_17_full,
            10, 2
        ),

        // День 18. Лазанья
        Tip(
            18,
            R.string.recipe_18_title,
            R.drawable.recipe_18,
            R.string.recipe_18_short,
            R.string.recipe_18_ingredients,
            R.string.recipe_18_full,
            90, 4
        ),

        // День 19. Винегрет
        Tip(
            19,
            R.string.recipe_19_title,
            R.drawable.recipe_19,
            R.string.recipe_19_short,
            R.string.recipe_19_ingredients,
            R.string.recipe_19_full,
            50, 4
        ),

        // День 20. Картофель по-деревенски
        Tip(
            20,
            R.string.recipe_20_title,
            R.drawable.recipe_20,
            R.string.recipe_20_short,
            R.string.recipe_20_ingredients,
            R.string.recipe_20_full,
            40, 4
        ),

        // День 21. Куриные котлеты
        Tip(
            21,
            R.string.recipe_21_title,
            R.drawable.recipe_21,
            R.string.recipe_21_short,
            R.string.recipe_21_ingredients,
            R.string.recipe_21_full,
            35, 4
        ),

        // День 22. Поке с лососем
        Tip(
            22,
            R.string.recipe_22_title,
            R.drawable.recipe_22,
            R.string.recipe_22_short,
            R.string.recipe_22_ingredients,
            R.string.recipe_22_full,
            30, 2
        ),

        // День 23. Французский луковый суп
        Tip(
            23,
            R.string.recipe_23_title,
            R.drawable.recipe_23,
            R.string.recipe_23_short,
            R.string.recipe_23_ingredients,
            R.string.recipe_23_full,
            60, 4
        ),

        // День 24. Овощное рагу
        Tip(
            24,
            R.string.recipe_24_title,
            R.drawable.recipe_24,
            R.string.recipe_24_short,
            R.string.recipe_24_ingredients,
            R.string.recipe_24_full,
            40, 4
        ),

        // День 25. Домашний бургер
        Tip(
            25,
            R.string.recipe_25_title,
            R.drawable.recipe_25,
            R.string.recipe_25_short,
            R.string.recipe_25_ingredients,
            R.string.recipe_25_full,
            30, 2
        ),

        // День 26. Паста Болоньезе
        Tip(
            26,
            R.string.recipe_26_title,
            R.drawable.recipe_26,
            R.string.recipe_26_short,
            R.string.recipe_26_ingredients,
            R.string.recipe_26_full,
            60, 4
        ),

        // День 27. Банановые панкейки
        Tip(
            27,
            R.string.recipe_27_title,
            R.drawable.recipe_27,
            R.string.recipe_27_short,
            R.string.recipe_27_ingredients,
            R.string.recipe_27_full,
            20, 2
        ),

        // День 28. Яблочная шарлотка
        Tip(
            28,
            R.string.recipe_28_title,
            R.drawable.recipe_28,
            R.string.recipe_28_short,
            R.string.recipe_28_ingredients,
            R.string.recipe_28_full,
            50, 6
        ),

        // День 29. Шоколадный брауни
        Tip(
            29,
            R.string.recipe_29_title,
            R.drawable.recipe_29,
            R.string.recipe_29_short,
            R.string.recipe_29_ingredients,
            R.string.recipe_29_full,
            40, 6
        ),

        // День 30. Тирамису
        Tip(
            30,
            R.string.recipe_30_title,
            R.drawable.recipe_30,
            R.string.recipe_30_short,
            R.string.recipe_30_ingredients,
            R.string.recipe_30_full,
            30, 6
        )
    )

    /**
     * Возвращает полный список рецептов.
     */
    fun getTips(): List<Tip> {
        return tips
    }

    /**
     * Возвращает рецепт по номеру дня.
     * Если рецепт не найден, возвращает null.
     */
    fun getTipByDay(day: Int): Tip? {
        return tips.find { it.day == day }
    }
}
