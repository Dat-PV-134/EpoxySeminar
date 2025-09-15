package com.rekoj134.epoxyseminar

import android.widget.ImageView
import androidx.databinding.BindingAdapter
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions

@BindingAdapter("bind:imgUrl", "bind:isSelected")
fun loadImageFromUrl(view: ImageView, url: String?, isSelected: Boolean) {
    if (!isSelected) {
        Glide.with(view.context)
            .load(url)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .placeholder(R.drawable.img_test)
            .error(R.drawable.img_test)
            .transition(DrawableTransitionOptions.withCrossFade())
            .into(view)
    } else {
        Glide.with(view.context)
            .load(R.drawable.img_test)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .placeholder(R.drawable.img_test)
            .error(R.drawable.img_test)
            .transition(DrawableTransitionOptions.withCrossFade())
            .into(view)
    }
}
