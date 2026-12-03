package com.tor07.lab3mobile

import org.junit.Assert.*
import org.junit.Test

/**
 * Модульные тесты репозитория рецептов.
 */
class TipRepositoryTest {

    /**
     * Проверка количества рецептов.
     */
    @Test
    fun repositoryContainsExactlyThirtyRecipes() {
        val tips = TipRepository.getTips()

        assertEquals(30, tips.size)
    }

    /**
     * Проверка последовательности дней.
     */
    @Test
    fun recipeDaysAreSequential() {
        val days = TipRepository.getTips().map { it.day }

        assertEquals((1..30).toList(), days)
    }

    /**
     * Проверка уникальности номеров дней.
     */
    @Test
    fun recipeDaysAreUnique() {
        val days = TipRepository.getTips().map { it.day }

        assertEquals(days.size, days.toSet().size)
    }

    /**
     * Проверка получения первого рецепта.
     */
    @Test
    fun firstRecipeCanBeFound() {
        val tip = TipRepository.getTipByDay(1)

        assertNotNull(tip)
        assertEquals(1, tip?.day)
        assertEquals(R.string.recipe_01_title, tip?.titleResId)
    }

    /**
     * Проверка получения промежуточного рецепта.
     */
    @Test
    fun middleRecipeCanBeFound() {
        val tip = TipRepository.getTipByDay(15)

        assertNotNull(tip)
        assertEquals(15, tip?.day)
        assertEquals(R.string.recipe_15_title, tip?.titleResId)
    }

    /**
     * Проверка получения последнего рецепта.
     */
    @Test
    fun lastRecipeCanBeFound() {
        val tip = TipRepository.getTipByDay(30)

        assertNotNull(tip)
        assertEquals(30, tip?.day)
        assertEquals(R.string.recipe_30_title, tip?.titleResId)
    }

    /**
     * Проверка поиска всех существующих рецептов.
     */
    @Test
    fun allRecipesCanBeFoundByDay() {
        val tips = TipRepository.getTips()

        for (tip in tips) {
            assertEquals(
                tip,
                TipRepository.getTipByDay(tip.day)
            )
        }
    }

    /**
     * Проверка отрицательного номера дня.
     */
    @Test
    fun negativeDayReturnsNull() {
        assertNull(TipRepository.getTipByDay(-1))
    }

    /**
     * Проверка нулевого номера дня.
     */
    @Test
    fun zeroDayReturnsNull() {
        assertNull(TipRepository.getTipByDay(0))
    }

    /**
     * Проверка номера за пределами коллекции.
     */
    @Test
    fun dayAboveThirtyReturnsNull() {
        assertNull(TipRepository.getTipByDay(31))
    }

    /**
     * Проверка времени приготовления.
     */
    @Test
    fun allCookingTimesArePositive() {
        val tips = TipRepository.getTips()

        assertTrue(
            tips.all { it.cookingTimeMinutes > 0 }
        )
    }

    /**
     * Проверка количества порций.
     */
    @Test
    fun allServingCountsArePositive() {
        val tips = TipRepository.getTips()

        assertTrue(
            tips.all { it.servings > 0 }
        )
    }

    /**
     * Проверка уникальности изображений.
     */
    @Test
    fun allRecipeImagesAreUnique() {
        val images = TipRepository.getTips()
            .map { it.imageResId }

        assertEquals(30, images.toSet().size)
    }

    /**
     * Проверка уникальности названий.
     */
    @Test
    fun allRecipeTitleResourcesAreUnique() {
        val titles = TipRepository.getTips()
            .map { it.titleResId }

        assertEquals(30, titles.toSet().size)
    }

    /**
     * Проверка наличия идентификаторов ресурсов.
     */
    @Test
    fun allRecipesHaveResourceIds() {
        val tips = TipRepository.getTips()

        for (tip in tips) {
            assertNotEquals(0, tip.titleResId)
            assertNotEquals(0, tip.imageResId)
            assertNotEquals(0, tip.shortDescriptionResId)
            assertNotEquals(0, tip.ingredientsResId)
            assertNotEquals(0, tip.fullDescriptionResId)
        }
    }
}
