package com.training.mainassesment2.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.training.mainassesment2.entity.GalleryItems

@Database(entities = [GalleryItems::class], version = 1)
abstract class












GalleryDatabase : RoomDatabase() {

    abstract val galleryDao : GalleryDAO


    companion object{

        private var galleryDatabase: GalleryDatabase ?= null

        fun getInstance(context: Context) : GalleryDatabase{
        synchronized(this){

            var instance = galleryDatabase
            if(instance == null){

                instance = Room.databaseBuilder(
                    context,
                    GalleryDatabase::class.java,
                    "gallery_db"
                ).allowMainThreadQueries().build()

            }

            galleryDatabase = instance
            return instance
        }



    }
    }



}