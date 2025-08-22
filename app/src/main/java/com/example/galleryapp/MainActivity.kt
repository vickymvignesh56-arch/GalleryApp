package com.example.galleryapp

import android.os.Bundle
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import com.training.mainassesment2.database.GalleryDatabase
import com.training.mainassesment2.fragments.FavoriteFragment
import com.training.mainassesment2.fragments.HomeFragment
import com.training.mainassesment2.fragmentstateadapter.FragmentAdapter
import com.training.mainassesment2.repo.Repository

class MainActivity : AppCompatActivity() {

    lateinit var search: EditText
    lateinit var tabLayout: TabLayout
    lateinit var viewPager2: ViewPager2


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)



        tabLayout = findViewById(R.id.tabLayout)
        viewPager2 = findViewById(R.id.viewpager2)


        //DataBase
        var database = GalleryDatabase.getInstance(this)
        val repo = Repository(database)


        val fragAdapter = FragmentAdapter(supportFragmentManager, lifecycle)
        fragAdapter.addFragments(HomeFragment())
        fragAdapter.addFragments(FavoriteFragment(repo))

        viewPager2.adapter = fragAdapter
        viewPager2.orientation = ViewPager2.ORIENTATION_HORIZONTAL




        TabLayoutMediator(tabLayout, viewPager2) {
         tabs, pos ->
            if (pos == 0) {
                tabs.setText("Home")
                tabs.setIcon(R.drawable.home)
            }
            if (pos == 1) {
                tabs.setText("Favorites")
                tabs.setIcon(R.drawable.favorite)
            }

        }.attach()


    }
}