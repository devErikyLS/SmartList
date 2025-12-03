package com.example.smartlist.presentation.ui.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onSplashFinished: () -> Unit) {

    val alpha = remember { Animatable(0f) }
    val offsetY = remember { Animatable(0f) } // 0 = posição "natural"

    LaunchedEffect(Unit) {
        // entra: fade in + sobe um pouco
        alpha.animateTo(
            1f,
            tween(durationMillis = 800, easing = FastOutSlowInEasing)
        )
        offsetY.animateTo(
            -18f, // sobe 18dp, sem cortar
            tween(durationMillis = 800, easing = FastOutSlowInEasing)
        )

        // pausa pra apreciar
        delay(500)

        // volta pra posição natural (0f) com a mesma suavidade
        offsetY.animateTo(
            0f,
            tween(durationMillis = 800, easing = FastOutSlowInEasing)
        )

        // fade out suave
        alpha.animateTo(
            0f,
            tween(durationMillis = 600, easing = FastOutSlowInEasing)
        )

        onSplashFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFDF1E0)), // fundo terroso claro
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(bottom = 32.dp) // garante respiro extra embaixo
        ) {
            Icon(
                imageVector = Icons.Default.ShoppingCart,
                contentDescription = "Logo",
                tint = Color(0xFFF47E3E), // laranja principal
                modifier = Modifier
                    .size(96.dp)
                    .alpha(alpha.value)
                    .offset(y = offsetY.value.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "SmartList",
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFFC76733),
                modifier = Modifier.alpha(alpha.value)
            )

            Spacer(Modifier.height(6.dp))

            Text(
                text = "Sua lista inteligente",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF8B6F47),
                modifier = Modifier.alpha(alpha.value)
            )
        }
    }
}
