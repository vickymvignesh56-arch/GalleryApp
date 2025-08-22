package com.training.mainassesment2.fragments

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.GridLayoutManager
import com.training.mainassesment2.R
import com.training.mainassesment2.SaveImage
import com.training.mainassesment2.adapters.HomeAdapter
import com.training.mainassesment2.database.GalleryDatabase
import com.training.mainassesment2.databinding.FragmentFavoriteBinding
import com.training.mainassesment2.repo.Repository

class FavoriteFragment(repository: Repository) : Fragment() {

    lateinit var binding : FragmentFavoriteBinding
    lateinit var repo : Repository


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment


        binding = FragmentFavoriteBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        var database = GalleryDatabase.getInstance(view.context)
        repo = Repository(database)


    }

    override fun onResume() {
        super.onResume()
        repo.getFavItems().observe(viewLifecycleOwner, Observer{
            val adapter = HomeAdapter(it)
            binding.HomeRecyclerView.adapter = adapter
            binding.HomeRecyclerView.layoutManager = GridLayoutManager(context,2)
        })

    }







}