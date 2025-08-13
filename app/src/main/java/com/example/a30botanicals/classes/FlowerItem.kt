package com.example.a30botanicals.classes

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class FlowerItem(
    @DrawableRes val image: Int,
    @StringRes val name: Int,
    @StringRes val scientificName: Int,
    @StringRes val description: Int
)
