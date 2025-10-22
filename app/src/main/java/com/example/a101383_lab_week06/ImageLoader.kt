package com.example.a101383_lab_week06
import android.widget.ImageView

interface ImageLoader {
    fun  loadImage(imageUrl: String, imageView: ImageView)
}