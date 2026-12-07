package com.example.familyguardparent.ui.noticModal.fragemant

import android.view.LayoutInflater
import android.view.ViewGroup
import com.example.familyguardparent.baseBind.BaseBindFragment
import com.example.familyguardparent.databinding.FragmentNoticeBinding


class NoticeFragment : BaseBindFragment<FragmentNoticeBinding>() {
    override fun getViewBinding(
        inflater: LayoutInflater, container: ViewGroup?
    ): FragmentNoticeBinding {
        return FragmentNoticeBinding.inflate(
            inflater, container, false
        )
    }

    override fun initView() {

    }
}