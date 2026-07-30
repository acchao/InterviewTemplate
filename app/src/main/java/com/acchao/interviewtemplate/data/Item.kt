package com.acchao.interviewtemplate.data

/**
 * A single domain item rendered in the example list screen.
 *
 * In a real feature this would map from the network DTO returned by [ItemApi].
 */
data class Item(
    val id: Int,
    val title: String,
    val description: String
)
