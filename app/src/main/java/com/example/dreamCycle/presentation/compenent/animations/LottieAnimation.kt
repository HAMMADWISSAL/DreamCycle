package com.example.dreamCycle.presentation.component.animations

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.airbnb.lottie.compose.*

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
        animationRes = android.R.raw.progress_medium_material,
        modifier = modifier
    )
}

@Composable
fun MoonAnimation(modifier: Modifier = Modifier) {
    LottieAnimation(
        animationRes = android.R.raw.progress_medium_material, // Replace with moon animation
        modifier = modifier
    )
}