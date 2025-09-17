package com.example.animationproject


import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition


@Composable
fun AskDoubtButtonWithHand(
    onClick: () -> Unit ,
    enabled :  Boolean
) {


    //snappy and fast
    val animatedScale by animateFloatAsState(
        targetValue = if (enabled) 1f else 0.7f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioLowBouncy,
            stiffness = Spring.StiffnessHigh
        ),
        label = "scale"
    )

    Box(contentAlignment = Alignment.TopCenter) {
        Button(
            onClick = onClick,
            shape = RoundedCornerShape(60),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF036ECB),
                contentColor = Color.White
            ),
            modifier = Modifier.height(56.dp)
                .graphicsLayer(
                scaleX = animatedScale,
                scaleY = animatedScale
            ),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp)
        ) {
            Text(
                text = "Ask Doubt?",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium
            )
        }

        val composition by rememberLottieComposition(
            LottieCompositionSpec.RawRes(R.raw.click)
        )
        val progress by animateLottieCompositionAsState(
            composition = composition,
            iterations = LottieConstants.IterateForever,
            isPlaying = true
        )

        LottieAnimation(
            composition = composition,
            progress = { progress },
            modifier = Modifier
                .size(48.dp)
                .offset(y = 20.dp)
                .scale(3f)
                .graphicsLayer(
                    scaleX = animatedScale,
                    scaleY = animatedScale
                )
        )
    }
}


