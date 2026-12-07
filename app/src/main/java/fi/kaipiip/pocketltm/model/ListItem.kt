package fi.kaipiip.pocketltm.model

/**
 * A data class for Items on Simple lists
 * */
data class ListItem (
    val title: String,
    val completion: Boolean = false
)
