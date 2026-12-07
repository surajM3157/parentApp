package com.example.familyguardparent.ui.mainModal.activity

import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.graphics.drawable.Drawable
import androidx.core.content.ContextCompat
import com.example.familyguardparent.R
import com.example.familyguardparent.baseBind.BaseBindActivity
import com.example.familyguardparent.databinding.ActivityMainBinding
import com.example.familyguardparent.databinding.ItemTabBinding
import com.example.familyguardparent.ui.mainModal.adapter.ViewPagerAdapter
import com.example.familyguardparent.utility.extension.getColorInt
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator


class MainActivity : BaseBindActivity<ActivityMainBinding>() {

    private lateinit var adapter: ViewPagerAdapter

    override fun getViewBinding() = ActivityMainBinding.inflate(layoutInflater)

    override fun initView() {

        adapter = ViewPagerAdapter(this)
        binding.viewPager.adapter = adapter

        setupTabLayout()
        openAlarmScreen()
    }

    private fun setupTabLayout() {

        val tabTitles = listOf(
            getString(R.string.notice),
            getString(R.string.device),
            getString(R.string.my_profile)
        )

        val tabIcons = listOf(
            R.drawable.ic_bell,
            R.drawable.ic_phone,
            R.drawable.ic_user
        )

        TabLayoutMediator(
            binding.tabLayout,
            binding.viewPager
        ) { tab, position ->

            val tabBinding = ItemTabBinding.inflate(layoutInflater)

            tabBinding.tabIcon.setImageResource(tabIcons[position])
            tabBinding.tabTitle.text = tabTitles[position]

            tab.customView = tabBinding.root

        }.attach()

        binding.tabLayout.addOnTabSelectedListener(
            object : TabLayout.OnTabSelectedListener {

                override fun onTabSelected(tab: TabLayout.Tab) {
                    updateTab(tab, true)
                }

                override fun onTabUnselected(tab: TabLayout.Tab) {
                    updateTab(tab, false)
                }

                override fun onTabReselected(tab: TabLayout.Tab) {
                    updateTab(tab, true)
                }
            }
        )

        updateTab(binding.tabLayout.getTabAt(1)!!, true)
    }

    private fun updateTab(tab: TabLayout.Tab, selected: Boolean) {

        val tabBinding = tab.customView?.let {
            ItemTabBinding.bind(it)
        } ?: return

        tabBinding.iconContainer.isSelected = selected

//        tabBinding.tabIcon.setColorFilter(
//            if (selected) Color.WHITE
//            else getColorInt(R.color.icon_color)
//        )
        tabBinding.tabIcon.background =
            if (selected) {
                ContextCompat.getDrawable(
                    this,
                    R.drawable.ic_device_indicator
                )
            } else {
                ColorDrawable(Color.parseColor("#000000"))
            }
        tabBinding.tabTitle.setTextColor(
            if (selected) getColorInt(R.color.icon_color)
            else Color.parseColor("#000000")
        )
    }

    private fun openAlarmScreen() {
        binding.viewPager.setCurrentItem(1, false)
    }
}
