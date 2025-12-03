package com.example.smartlist.presentation.ui.splash

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight

@Composable
fun SplashLogo(
    modifier: Modifier = Modifier
) {
    val iconAlpha = rememberFadeInAnimation()
    val iconScale = rememberScaleInAnimation()

    val textAlpha = rememberFadeInAnimation(duration = 1200)
    val textOffset = rememberSlideUpAnimation(duration = 1200)

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Default.ShoppingCart,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary, // laranja principal
            modifier = Modifier
                .size(96.dp)
                .scale(iconScale)
                .alpha(iconAlpha)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "SmartList",
            fontSize = 32.sp,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.primary, // ou um marrom/laranja mais escuro
            modifier = Modifier
                .alpha(textAlpha)
                .offset(y = textOffset.dp)
        )

        Spacer(Modifier.height(6.dp))

        Text(
            text = "Sua lista inteligente",
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.secondary, // pode mapear pro #8B6F47
            modifier = Modifier.alpha(textAlpha)
        )
    }
}
