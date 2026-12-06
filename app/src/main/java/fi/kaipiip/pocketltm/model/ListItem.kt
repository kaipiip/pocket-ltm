package fi.kaipiip.pocketltm.model

import kotlinx.serialization.Serializable

/**
 * A data class for Items on Simple lists
 * */
@Serializable
data class ListItem (
    val title: String,
    val completion: Boolean = false
)
