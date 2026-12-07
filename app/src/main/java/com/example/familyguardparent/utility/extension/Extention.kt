package com.example.familyguardparent.utility.extension

import android.content.Context
import androidx.core.content.ContextCompat

fun Context.getColorInt(colorResId: Int): Int {
    return ContextCompat.getColor(this, colorResId)
}