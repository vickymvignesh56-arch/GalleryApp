package com.training.mainassesment2.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class GalleryItems(
    @PrimaryKey(autoGenerate = true)
    val id : Int,
    val category: String,
    val imageUri : String,
    val favorite : Boolean = false

)
