package com.example.familyguardparent.ui.onBoardingModal.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.familyguardparent.databinding.ItemOnboardingBinding


class OnboardingAdapter(
    private val images: IntArray, private val descriptions: IntArray
) : RecyclerView.Adapter<OnboardingAdapter.ViewHolder>() {

    inner class ViewHolder(
        val binding: ItemOnboardingBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup, viewType: Int
    ): ViewHolder {

        val binding = ItemOnboardingBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )

        return ViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ViewHolder, position: Int
    ) {
        holder.binding.ivLocation.setImageResource(images[position])

        holder.binding.tvDescription.setText(
            descriptions[position]
        )
    }

    override fun getItemCount(): Int = images.size
}
