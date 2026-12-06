package fi.kaipiip.pocketltm.model

/**
 * A data class for Ingredients on Recipes
 * */
data class Ingredient (
    val title: String,
    val completion: Boolean = false,
    val amount: Float,
    val unit: Unit
)
