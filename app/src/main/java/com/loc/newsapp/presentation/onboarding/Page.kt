package com.loc.newsapp.presentation.onboarding

import androidx.annotation.DrawableRes
import com.loc.newsapp.R

data class Page(
    val title: String ,
    val description:String,
    @DrawableRes val image:Int
)

val pages = listOf(
    Page(
        title = "Lorem ipsum 1",
        description = "Lorem ipsum description one",
        image = R.drawable.onboarding1
    ),
    Page(
        title = "Lorem ipsum 2",
        description = "Lorem ipsum description two",
        image = R.drawable.onboarding2
    ),
    Page(
        title = "Lorem ipsum 3",
        description = "Lorem ipsum description three",
        image = R.drawable.onboarding3
    ),
)