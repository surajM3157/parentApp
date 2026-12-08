package com.example.familyguardparent.ui.onBoardingModal.activity


import android.content.Intent
import android.view.View
import android.widget.LinearLayout
import androidx.viewpager2.widget.ViewPager2
import com.example.familyguardparent.R
import com.example.familyguardparent.baseBind.BaseBindActivity
import com.example.familyguardparent.databinding.ActivityOnboardingBinding
import com.example.familyguardparent.ui.onBoardingModal.adapter.OnboardingAdapter


class OnboardingActivity : BaseBindActivity<ActivityOnboardingBinding>() {

    override fun getViewBinding() = ActivityOnboardingBinding.inflate(layoutInflater)

    private val images = intArrayOf(
        R.drawable.img_location,
        R.drawable.img_generated_illustration,
        R.drawable.img_comera_microphone
    )

    private val descriptions = intArrayOf(
        R.string.track_detaile, R.string.child_notification, R.string.camera_and_microphone
    )

    override fun initView() {

        binding.viewPager.adapter = OnboardingAdapter(images, descriptions)

        setupIndicators()

        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {

            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)

                updateIndicators(position)

                binding.btnNext.text = if (position == images.lastIndex) {
                    getString(R.string.get_start)

                } else {
                    getString(R.string.next)
                }
                binding.tvSkip.visibility =
                    if (position == images.lastIndex) View.GONE else View.VISIBLE
            }
        })

        binding.btnNext.setOnClickListener {
            val currentPosition = binding.viewPager.currentItem
            if (currentPosition < images.lastIndex) {
                binding.viewPager.currentItem = currentPosition + 1
            } else {
                finishOnboarding()
            }
        }
        binding.tvSkip.setOnClickListener {
            binding.viewPager.currentItem = images.lastIndex

        }
    }

    private fun setupIndicators() {

        binding.layoutIndicator.removeAllViews()
        repeat(images.size) {

            val dot = View(this)
            val params = LinearLayout.LayoutParams(10, 10)
            params.setMargins(5, 0, 5, 0)
            dot.layoutParams = params
            dot.setBackgroundResource(R.drawable.indicator_unselected)
            binding.layoutIndicator.addView(dot)
        }
        updateIndicators(0)
    }

    private fun updateIndicators(position: Int) {
        for (i in 0 until binding.layoutIndicator.childCount) {
            val dot = binding.layoutIndicator.getChildAt(i)
            dot.setBackgroundResource(
                if (i == position) {
                    R.drawable.indicator_selected
                } else {
                    R.drawable.indicator_unselected
                }
            )
        }
    }

    private fun finishOnboarding() {
        startActivity(Intent(this, SignInActivity::class.java))
//        finish()
    }
}
