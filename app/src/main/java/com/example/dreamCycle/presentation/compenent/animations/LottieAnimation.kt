package com.example.dreamcycle.presentation.compenent.animations

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.airbnb.lottie.Lottie
import com.airbnb.lottie.compose.*
import com.example.dreamCycle.R // Import your project's R file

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

    Lottie( // The composable is named Lottie, not LottieAnimation
        composition = composition,
        progress = { progress },
        modifier = modifier
    )
}

@Composable
fun LoadingAnimation(modifier: Modifier = Modifier) {
    LottieAnimation(
        // This will now correctly resolve to your local file
        animationRes = R.raw.loading_animation,
        modifier = modifier
    )
}

@Composable
fun MoonAnimation(modifier: Modifier = Modifier) {
    LottieAnimation(
        // This will now correctly resolve to your local file
        animationRes = R.raw.moon_stars,
        modifier = modifier
    )
}
