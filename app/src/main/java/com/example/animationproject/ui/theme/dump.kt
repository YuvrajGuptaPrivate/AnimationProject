package com.example.animationproject.ui.theme



//
//@Composable
//fun AskDoubtButtonWithHand(
//    onClick: () -> Unit,
//    isReturningFromActivity: Boolean = false
//) {
//    val scale = remember { Animatable(1f) }
//
//    LaunchedEffect(isReturningFromActivity) {
//        if (isReturningFromActivity) {
//            scale.snapTo(0.3f)
//            scale.animateTo(
//                targetValue = 1f,
//                animationSpec = spring(
//                    dampingRatio = Spring.DampingRatioMediumBouncy,
//                    stiffness = Spring.StiffnessLow
//                )
//            )
//        }
//    }
//
//    Box(contentAlignment = Alignment.TopCenter) {
//        Button(
//            onClick = {
//                onClick()
//            },
//            shape = RoundedCornerShape(50),
//            colors = ButtonDefaults.buttonColors(
//                containerColor = Color(0xFF036ECB),
//                contentColor = Color.White
//            ),
//            modifier = Modifier
//                .height(56.dp)
//                .scale(scale.value),
//            elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp)
//        ) {
//            Text(
//                text = "Ask Doubt?",
//                fontSize = 18.sp,
//                fontWeight = FontWeight.Medium
//            )
//        }
//
//        val composition by rememberLottieComposition(
//            LottieCompositionSpec.RawRes(R.raw.click)
//        )
//        val progress by animateLottieCompositionAsState(
//            composition = composition,
//            iterations = LottieConstants.IterateForever,
//            isPlaying = true
//        )
//        LottieAnimation(
//            composition = composition,
//            progress = { progress },
//            modifier = Modifier
//                .size(48.dp)
//                .offset(y = 20.dp)
//                .scale(3f * scale.value)
//        )
//    }
//}

//@Composable
//fun AskDoubtButtonWithHandClickAnimation(
//    onClick: () -> Unit,
//    isReturningFromActivity: Boolean = false
//) {
//    val scale = remember { Animatable(1f) }
//
//    LaunchedEffect(isReturningFromActivity) {
//        if (isReturningFromActivity) {
//            scale.snapTo(0.3f)
//            scale.animateTo(
//                targetValue = 1f,
//                animationSpec = spring(
//                    dampingRatio = Spring.DampingRatioMediumBouncy,
//                    stiffness = Spring.StiffnessLow
//                )
//            )
//        }
//    }
//
//    Box(contentAlignment = Alignment.TopCenter) {
//        Button(
//            onClick = {
//                kotlinx.coroutines.GlobalScope.launch {
//                    scale.animateTo(
//                        targetValue = 0.3f,
//                        animationSpec = spring(
//                            dampingRatio = Spring.DampingRatioNoBouncy,
//                            stiffness = Spring.StiffnessMedium
//                        )
//                    )
//                    onClick()
//                }
//            },
//            shape = RoundedCornerShape(50),
//            colors = ButtonDefaults.buttonColors(
//                containerColor = Color(0xFF036ECB),
//                contentColor = Color.White
//            ),
//            modifier = Modifier
//                .height(56.dp)
//                .scale(scale.value),
//            elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp)
//        ) {
//            Text(
//                text = "Ask Doubt?",
//                fontSize = 18.sp,
//                fontWeight = FontWeight.Medium
//            )
//        }
//
//        val composition by rememberLottieComposition(
//            LottieCompositionSpec.RawRes(R.raw.click)
//        )
//        val progress by animateLottieCompositionAsState(
//            composition = composition,
//            iterations = LottieConstants.IterateForever,
//            isPlaying = true
//        )
//        LottieAnimation(
//            composition = composition,
//            progress = { progress },
//            modifier = Modifier
//                .size(48.dp)
//                .offset(y = 20.dp)
//                .scale(3f * scale.value)
//        )
//    }
//}

