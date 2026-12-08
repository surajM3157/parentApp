package com.example.familyguardparent.ui.mainModal.adapter

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.familyguardparent.ui.deviceModal.fragemant.DeviceFragment
import com.example.familyguardparent.ui.mainModal.activity.MainActivity
import com.example.familyguardparent.ui.myProfileModal.fragemant.MyProfileFragment
import com.example.familyguardparent.ui.noticModal.fragemant.NoticeFragment

class ViewPagerAdapter(
    activity: MainActivity
) : FragmentStateAdapter(activity) {

    override fun getItemCount() = 3

    override fun createFragment(position: Int): Fragment {

        return when (position) {
            0 -> NoticeFragment()
            1 -> DeviceFragment()
            2 -> MyProfileFragment()
            else -> DeviceFragment()
        }
    }
}