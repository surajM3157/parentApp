package com.example.familyguardparent.ui.homeModal.activity

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.familyguardparent.R
import com.example.familyguardparent.baseBind.BaseBindActivity
import com.example.familyguardparent.databinding.ActivityRemoteMonitoringBinding
import com.example.familyguardparent.ui.mainModal.activity.MainActivity

class RemoteMonitoringActivity : BaseBindActivity<ActivityRemoteMonitoringBinding>(){
    override fun getViewBinding() = ActivityRemoteMonitoringBinding.inflate(layoutInflater)
    override fun initView() {
        onClickSetup()
    }

    private fun onClickSetup() {


        binding.btnNext.setOnClickListener {
            navigateToNext()
        }
    }


    private fun navigateToNext() {
        val intent = Intent(this, SignInActivity::class.java)
        startActivity(intent)
        finish()
    }

}
