package com.example.familyguardparent.ui.deviceModal.fragemant

import android.view.LayoutInflater
import android.view.ViewGroup
import com.example.familyguardparent.baseBind.BaseBindFragment
import com.example.familyguardparent.databinding.FragmentDeviceBinding

class DeviceFragment : BaseBindFragment<FragmentDeviceBinding>() {
    override fun getViewBinding(inflater: LayoutInflater, container: ViewGroup?): FragmentDeviceBinding {
        return FragmentDeviceBinding.inflate(
            inflater, container, false
        )
    }
    override fun initView() {

    }
}