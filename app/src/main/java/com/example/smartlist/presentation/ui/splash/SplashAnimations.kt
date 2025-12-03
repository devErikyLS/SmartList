package com.example.smartlist.presentation.ui.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember

@Composable
fun rememberFadeInAnimation(duration: Int = 900): Float {
    val alpha = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        alpha.animateTo(
            1f,
            animationSpec = tween(duration, easing = FastOutSlowInEasing)
        )
    }

    return alpha.value
}

@Composable
fun rememberScaleInAnimation(
    initialScale: Float = 0.85f,
    duration: Int = 900
): Float {
    val scale = remember { Animatable(initialScale) }

    LaunchedEffect(Unit) {
        scale.animateTo(
            1f,
            animationSpec = tween(duration, easing = FastOutSlowInEasing)
        )
    }

    return scale.value
}

@Composable
fun rememberSlideUpAnimation(
    initialOffset: Float = 16f, // começa levemente mais embaixo e sobe
    duration: Int = 900
): Float {
    val offsetY = remember { Animatable(initialOffset) }

    LaunchedEffect(Unit) {
        offsetY.animateTo(
            0f,
            animationSpec = tween(duration, easing = FastOutSlowInEasing)
        )
    }

    return offsetY.value
}
