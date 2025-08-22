package com.training.mainassesment2.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.training.mainassesment2.entity.GalleryItems

@Dao
interface GalleryDAO {


    @Insert
    fun insert(galleryItems: GalleryItems)

    @Update
    fun update(galleryItems: GalleryItems)

    @Delete
    fun delete(galleryItems: GalleryItems)

    @Query("SELECT * FROM galleryitems")
    fun getAllItems(): LiveData<List<GalleryItems>>

    @Query("SELECT * FROM galleryitems WHERE favorite = 1")
    fun getFavItems(): LiveData<List<GalleryItems>>

    @Query(value = "SELECT * FROM galleryitems WHERE category = :query")
    fun searchFavNote(query: String?): LiveData<List<GalleryItems>>



}