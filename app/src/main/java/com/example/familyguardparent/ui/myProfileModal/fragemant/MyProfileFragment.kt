package com.example.familyguardparent.ui.myProfileModal.fragemant


import android.view.LayoutInflater
import android.view.ViewGroup
import com.example.familyguardparent.baseBind.BaseBindFragment
import com.example.familyguardparent.databinding.FragmentMyProfileBinding

class MyProfileFragment : BaseBindFragment<FragmentMyProfileBinding>() {

    override fun getViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentMyProfileBinding {

        return FragmentMyProfileBinding.inflate(
            inflater,
            container,
            false
        )
    }
    override fun initView() {
    }
}