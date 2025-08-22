package com.example.galleryapp

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.LayoutInflater
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import com.bumptech.glide.Glide
import com.training.mainassesment2.database.GalleryDatabase
import com.training.mainassesment2.databinding.ActivitySaveImageBinding
import com.training.mainassesment2.entity.GalleryItems
import com.training.mainassesment2.repo.Repository
import kotlinx.coroutines.MainScope


class SaveImage : AppCompatActivity() {

    val IMAGE_PICK_CODE = 1001
    lateinit var binding: ActivitySaveImageBinding
    var uris: Uri? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_save_image)


        var database = GalleryDatabase.getInstance(this)
        val repo = Repository(database)


        binding = DataBindingUtil.inflate(
            LayoutInflater.from(this),
            R.layout.activity_save_image,
            null,
            false
        )
        setContentView(binding.root)

        var arrList = arrayListOf("Select Item","Cars", "Bikes", "Bus","Planets","Java")
        val arr: ArrayAdapter<String> = ArrayAdapter(
            applicationContext,
            R.layout.simple_spinner_dropdown_item,
            arrList
        )
        binding.category.adapter = arr


        binding.selectImage.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
            startActivityForResult(intent, IMAGE_PICK_CODE)
        }

        binding.cancel.setOnClickListener {

            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()

        }



        binding.fabAdd.setOnClickListener {

            val spin = binding.category.selectedItem.toString()
            if (spin != "Select Item" && uris != null) {
                repo.insert(GalleryItems(0, spin, uris.toString()))
                Toast.makeText(this, "Saved Image", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
            } else {

                Toast.makeText(this, "Select Category", Toast.LENGTH_SHORT).show()

            }


        }


    }


    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == IMAGE_PICK_CODE && resultCode == RESULT_OK) {
            data?.data?.let { uri ->
                showImage(uri);uris = uri
            }
        }


    }


    private fun showImage(uri: Uri) {
        Glide.with(this).load(uri).into(binding.showImg)

    }


}