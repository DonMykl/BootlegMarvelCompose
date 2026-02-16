package com.example.bootlegmarvel.model

import com.example.bootlegmarvel.R

object HeroRepository {
    object HeroesRepository {
        val heroes = listOf(
            Hero(
                nameRes = R.string.hero1,
                descriptionRes = R.string.description1,
                imageUrl = R.drawable.android_superhero1
            ),
            Hero(
                nameRes = R.string.hero2,
                descriptionRes = R.string.description2,
                imageUrl = R.drawable.android_superhero2
            ),
            Hero(
                nameRes = R.string.hero3,
                descriptionRes = R.string.description3,
                imageUrl = R.drawable.android_superhero3
            ),
            Hero(
                nameRes = R.string.hero4,
                descriptionRes = R.string.description4,
                imageUrl = R.drawable.android_superhero4
            ),
            Hero(
                nameRes = R.string.hero5,
                descriptionRes = R.string.description5,
                imageUrl = R.drawable.android_superhero5
            ),
            Hero(
                nameRes = R.string.hero6,
                descriptionRes = R.string.description6,
                imageUrl = R.drawable.android_superhero6
            )
        )
    }

}