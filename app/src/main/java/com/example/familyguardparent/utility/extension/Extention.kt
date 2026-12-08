package com.example.familyguardparent.utility.extension

import android.content.Context
import android.widget.Toast
import androidx.core.content.ContextCompat

fun Context.getColorInt(colorResId: Int): Int {
    return ContextCompat.getColor(this, colorResId)
}

 fun Context.showToast(message: String) {
    Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
}
