package com.example.checklist

import java.io.Serializable
import java.util.UUID

data class ChecklistItem(
    val id: String = UUID.randomUUID().toString(),
    val productName: String,
    val quantity: Int,
    val category: String,
    var isCompleted: Boolean = false
) : Serializable
