package com.training.mainassesment2.fragments

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.training.mainassesment2.R
import com.training.mainassesment2.SaveImage
import com.training.mainassesment2.adapters.HomeAdapter
import com.training.mainassesment2.database.GalleryDatabase
import com.training.mainassesment2.databinding.FragmentHomeBinding
import com.training.mainassesment2.repo.Repository


class HomeFragment() : Fragment() {

    lateinit var binding : FragmentHomeBinding
    lateinit var repo : Repository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        var database = GalleryDatabase.getInstance(view.context)
        repo = Repository(database)

        binding.addImage.setOnClickListener {
            val intent = Intent(context, SaveImage::class.java)
            context?.startActivity(intent)

        }

        binding.search.addTextChangedListener(object : TextWatcher{
            override fun beforeTextChanged(s: CharSequence?,start: Int,count: Int,after: Int) {
            }

            override fun onTextChanged(s: CharSequence?,start: Int,before: Int,count: Int) {
                val names = s.toString()
                searchNote(names)

            }

            override fun afterTextChanged(s: Editable?) {
            }

        })





    }

    override fun onResume() {
        super.onResume()
        repo.getAllData().observe(viewLifecycleOwner, Observer{
            val adapter = HomeAdapter(it)
            binding.HomeRecyclerView.adapter = adapter
            binding.HomeRecyclerView.layoutManager = GridLayoutManager(context,2)
        })

    }


    private fun searchNote(query : String?){
        val searchQuery = query.toString()

        repo.searchData(searchQuery).observe(viewLifecycleOwner,{
            val adapter = HomeAdapter(it)
            binding.HomeRecyclerView.adapter = adapter
            binding.HomeRecyclerView.layoutManager = GridLayoutManager(context,2)
        })
    }



}