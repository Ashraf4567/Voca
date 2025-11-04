package com.example.voca.feature.add_record.presentation.model

import androidx.annotation.DrawableRes
import com.example.voca.R

enum class Mood(
    val title: String,
    @DrawableRes val icon: Int
) {
    HAPPY("Happy", R.drawable.happy),
    CALM("Calm", R.drawable.calm),
    ANGRY("Angry", R.drawable.angry),
    BORED("Bored", R.drawable.bored),
    AWFUL("Awful", R.drawable.awful),
    DISAPPOINTED("Disappointed", R.drawable.disappointed),
    SURPRISED("Surprised", R.drawable.surprised),
    NEUTRAL("Neutral", R.drawable.neutral),
    LONELY("Lonely", R.drawable.lonely),
    MYSTERIOUS("Mysterious", R.drawable.mysterious),
    ROMANTIC("Romantic", R.drawable.romantic),
    SHAMEFUL("Shameful", R.drawable.shameful),
    SUSPICIOUS("Suspicious", R.drawable.suspicious),
    TENSE("Tense", R.drawable.tense),
    HUMOROUS("Humorous", R.drawable.humorous),
    DEPRESSED("Depressed", R.drawable.depressed);
    

}
