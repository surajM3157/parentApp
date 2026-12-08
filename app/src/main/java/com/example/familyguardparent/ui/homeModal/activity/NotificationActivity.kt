package com.example.familyguardparent.ui.homeModal.activity

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.familyguardparent.R
import com.example.familyguardparent.baseBind.BaseBindActivity
import com.example.familyguardparent.databinding.ActivityNotificationBinding
import com.example.familyguardparent.ui.mainModal.activity.MainActivity

class NotificationActivity : BaseBindActivity<ActivityNotificationBinding>(){
    override fun getViewBinding()= ActivityNotificationBinding.inflate(layoutInflater)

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
        val intent = Intent(this, RemoteMonitoringActivity::class.java)
        startActivity(intent)
        finish()
    }

}