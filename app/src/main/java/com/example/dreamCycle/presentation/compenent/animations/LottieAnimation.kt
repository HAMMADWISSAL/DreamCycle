package com.example.dreamcycle.presentation.compenent.animations

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.airbnb.lottie.compose.*
import com.example.dreamCycle.R // <-- Make sure this import is present

@Composable
fun LottieAnimation(
    animationRes: Int,
    modifier: Modifier = Modifier,
    iterations: Int = LottieConstants.IterateForever
) {
    val composition by rememberLottieComposition(
        LottieCompositionSpec.RawRes(animationRes)
    )
    val progress by animateLottieCompositionAsState(
        composition = composition,
        iterations = iterations
    )

    LottieAnimation(
        composition = composition,
        progress = { progress },
        modifier = modifier
    )
}

@Composable
fun LoadingAnimation(modifier: Modifier = Modifier) {
    LottieAnimation(
        // Use the new resource from your app's 'raw' folder
        animationRes = R.raw.loading_animation, // FIXED
        modifier = modifier
    )
}

@Composable
fun MoonAnimation(modifier: Modifier = Modifier) {
    LottieAnimation(
        // You'll do the same for the moon animation
        animationRes = R.raw.moon_stars, // Replace with your moon animation file
        modifier = modifier
    )
}
