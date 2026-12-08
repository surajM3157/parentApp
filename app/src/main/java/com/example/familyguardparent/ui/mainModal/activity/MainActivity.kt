package com.example.familyguardparent.ui.mainModal.activity

import android.content.res.ColorStateList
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

        openScreen()
        setupTabLayout()
    }

    private fun setupTabLayout() {

        val tabTitles = listOf(
            getString(R.string.notice), getString(R.string.device), getString(R.string.my_profile)
        )

        val tabIcons = listOf(
            R.drawable.ic_bell, R.drawable.ic_phone, R.drawable.ic_user
        )

        TabLayoutMediator(
            binding.tabLayout, binding.viewPager
        ) { tab, position ->

            val tabBinding = ItemTabBinding.inflate(layoutInflater)

            tabBinding.tabIcon.setImageResource(tabIcons[position])
            tabBinding.tabTitle.text = tabTitles[position]

            tab.customView = tabBinding.root

        }.attach()

        binding.tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {

            override fun onTabSelected(tab: TabLayout.Tab) {
                updateTab(tab, true)
            }

            override fun onTabUnselected(tab: TabLayout.Tab) {
                updateTab(tab, false)
            }

            override fun onTabReselected(tab: TabLayout.Tab) {
                updateTab(tab, true)
            }
        })

        for (i in 0 until binding.tabLayout.tabCount) {
            val tab = binding.tabLayout.getTabAt(i)
            if (tab != null) {
                updateTab(tab, i == binding.tabLayout.selectedTabPosition)
            }
        }
    }

    private fun updateTab(tab: TabLayout.Tab, selected: Boolean) {

        val tabBinding = tab.customView?.let {
            ItemTabBinding.bind(it)
        } ?: return

        tabBinding.iconContainer.isSelected = selected

        // Background change
        tabBinding.iconContainer.background = if (selected) {
                ContextCompat.getDrawable(this, R.drawable.ic_device_indicator)
            } else {
                null
            }

        // Icon tint color change
        tabBinding.tabIcon.imageTintList = ColorStateList.valueOf(
                getColorInt(
                    if (selected) {
                        R.color. icon_color
                    } else {
                        R.color.secondary_text
                    }
                )
            )

        // Text color change
        tabBinding.tabTitle.setTextColor(
            getColorInt(
                if (selected) {
                    R.color.text_color
                } else {
                    R.color. secondary_text
                }
            )
        )
    }
    private fun openScreen() {
        binding.viewPager.setCurrentItem(1, false)
    }
}
