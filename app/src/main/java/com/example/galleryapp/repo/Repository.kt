package com.training.mainassesment2.repo

import com.training.mainassesment2.database.GalleryDatabase
import com.training.mainassesment2.entity.GalleryItems

class Repository(val database: GalleryDatabase) {

    fun insert(galleryItems: GalleryItems) = database.galleryDao.insert(galleryItems)

    fun update(galleryItems: GalleryItems) = database.galleryDao.update(galleryItems)

    fun delete(galleryItems: GalleryItems) = database.galleryDao.delete(galleryItems)

    fun getAllData() = database.galleryDao.getAllItems()

    fun getFavItems() = database.galleryDao.getFavItems()

    fun searchData(query : String) = database.galleryDao.searchFavNote(query)


}