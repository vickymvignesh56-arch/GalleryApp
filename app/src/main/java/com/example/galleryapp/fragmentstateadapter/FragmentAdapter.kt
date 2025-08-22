package com.training.mainassesment2.fragmentstateadapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.lifecycle.Lifecycle
import androidx.viewpager2.adapter.FragmentStateAdapter

class FragmentAdapter(fragmentManager: FragmentManager, lifecycle: Lifecycle) :
    FragmentStateAdapter(fragmentManager, lifecycle) {

    var fragList = ArrayList<Fragment>()

    fun addFragments(fragment: Fragment) {
        fragList.add(fragment)
    }

    override fun createFragment(position: Int): Fragment {
        return fragList[position]
    }

    override fun getItemCount(): Int {
        return fragList.size
    }
}