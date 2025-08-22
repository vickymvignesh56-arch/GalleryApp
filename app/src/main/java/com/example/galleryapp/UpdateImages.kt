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
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import androidx.navigation.findNavController
import com.bumptech.glide.Glide
import com.training.mainassesment2.database.GalleryDatabase
import com.training.mainassesment2.databinding.ActivityUpdateImagesBinding
import com.training.mainassesment2.entity.GalleryItems
import com.training.mainassesment2.repo.Repository

class UpdateImages : AppCompatActivity() {

    val IMAGE_PICK_CODE = 1001
    var uris: Uri? = null

    lateinit var binding: ActivityUpdateImagesBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
//        setContentView(R.layout.activity_update_images)

        binding = DataBindingUtil.inflate(
            LayoutInflater.from(this),
            R.layout.activity_update_images,
            null,
            false
        )
        setContentView(binding.root)



        var database = GalleryDatabase.getInstance(this)
        val repo = Repository(database)


        val getId = intent.getIntExtra("id",0)
        val category = intent.getStringExtra("category")
        val imageUri = intent.getStringExtra("imageUri")
        val favorite = intent.getBooleanExtra("favorite",false)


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

        Glide.with(this).load(imageUri?.toUri()).into(binding.showImg)

        binding.fabAdd.setOnClickListener {

            val spin = binding.category.selectedItem.toString()
            if (spin != "Select Item" && (uris.toString() != "")) {
                repo.update(GalleryItems(getId, category.toString(), uris.toString(),favorite))
                Toast.makeText(this, "Saved Image", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Select Category", Toast.LENGTH_SHORT).show()
            }

        }

        binding.cancel.setOnClickListener {

            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()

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