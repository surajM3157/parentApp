package com.example.familyguardparent.ui.homeModal.activity


import android.content.Intent
import com.example.familyguardparent.baseBind.BaseBindActivity
import com.example.familyguardparent.databinding.ActivityLocationBinding
import com.example.familyguardparent.ui.mainModal.activity.MainActivity


class LocationActivity : BaseBindActivity<ActivityLocationBinding>() {

    override fun getViewBinding() =
        ActivityLocationBinding.inflate(layoutInflater)

    override fun initView() {
        onClickSetup()
    }

    private fun onClickSetup() {

        binding.tvSkip.setOnClickListener {
            navigateToHome()
        }

        binding.btnNext.setOnClickListener {
            navigateToNext()
        }
    }

    private fun navigateToHome() {
        val intent = Intent(this, SignInActivity::class.java)
        startActivity(intent)
        finish()
    }

    private fun navigateToNext() {
        val intent = Intent(this, NotificationActivity::class.java)
        startActivity(intent)
        finish()
    }
}
