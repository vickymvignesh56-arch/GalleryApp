package com.training.mainassesment2.adapters


import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView
import com.training.mainassesment2.databinding.ImagecardTemplateBinding
import com.training.mainassesment2.entity.GalleryItems
import androidx.core.net.toUri
import com.bumptech.glide.Glide
import com.training.mainassesment2.R
import com.training.mainassesment2.UpdateImages
import com.training.mainassesment2.database.GalleryDatabase
import com.training.mainassesment2.repo.Repository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class HomeAdapter(val galleryData: List<GalleryItems>) : RecyclerView.Adapter<HomeAdapter.ViewHolder>() {

    lateinit var repo : Repository

    class ViewHolder(val binding: ImagecardTemplateBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup,viewType: Int): ViewHolder {

        var database = GalleryDatabase.getInstance(parent.context)
        repo = Repository(database)


        return ViewHolder(ImagecardTemplateBinding.inflate(LayoutInflater.from(parent.context),parent,false))
    }

    override fun onBindViewHolder(holder: ViewHolder,position: Int) {

        val data = galleryData[position]
        Glide.with(holder.itemView.context).load(data.imageUri.toUri()).into(holder.binding.img)


        // Long Press to Delete
        holder.itemView.setOnLongClickListener {


            AlertDialog.Builder(holder.itemView.context).apply {
                setTitle("Delete Note")
                setMessage("You want to delete Note")
                setPositiveButton("Delete") { _, _ ->
                    CoroutineScope(Dispatchers.IO).launch {
                        repo.delete(data)
                    }

                }
                setNegativeButton("Cancel", null)
            }.create().show()


            false

        }


        holder.binding.fav.setOnClickListener {

            if(data.favorite == false){
                holder.binding.fav.setImageResource(R.drawable.favorite)
                repo.update(GalleryItems(data.id,data.category,data.imageUri,true))

            }else{
                holder.binding.fav.setImageResource(R.drawable.outline_favorite)
                repo.update(GalleryItems(data.id,data.category,data.imageUri,false))
            }


        }


        if(data.favorite == false){
            holder.binding.fav.setImageResource(R.drawable.outline_favorite)
        }else{
            holder.binding.fav.setImageResource(R.drawable.favorite)
        }


        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, UpdateImages::class.java)
            intent.putExtra("id",data.id)
            intent.putExtra("category",data.category)
            intent.putExtra("imageUri",data.imageUri)
            intent.putExtra("favorite",data.favorite)
            holder.itemView.context.startActivity(intent)


        }



    }

    override fun getItemCount(): Int {
        return galleryData.size
    }




}