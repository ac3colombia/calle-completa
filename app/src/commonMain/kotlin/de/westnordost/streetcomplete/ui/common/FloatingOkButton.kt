package de.westnordost.streetcomplete.ui.common

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import de.westnordost.streetcomplete.resources.*
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

/** Floating OK (check) button with animated pop-in/pop-out*/
@Composable
fun FloatingOkButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    visible: Boolean = true,
    enabled: Boolean = true,
) {
    AnimatedVisibility(
        visible = visible,
        modifier = modifier,
        enter = scaleIn(tween(100), initialScale = 0.5f) + fadeIn(tween(100)),
        exit = scaleOut(tween(100), targetScale = 0.5f) + fadeOut(tween(100)),
    ) {
        // Calle Completa: a ring pulses around the button so that it is not overlooked
        val pulse = rememberInfiniteTransition()
        val ringScale by pulse.animateFloat(
            initialValue = 1f,
            targetValue = 1.6f,
            animationSpec = infiniteRepeatable(tween(1200), RepeatMode.Restart),
        )
        val ringAlpha by pulse.animateFloat(
            initialValue = 0.8f,
            targetValue = 0f,
            animationSpec = infiniteRepeatable(tween(1200), RepeatMode.Restart),
        )
        Box(contentAlignment = Alignment.Center) {
            if (enabled) {
                Box(Modifier
                    .matchParentSize()
                    .graphicsLayer {
                        scaleX = ringScale
                        scaleY = ringScale
                        alpha = ringAlpha
                    }
                    .border(3.dp, MaterialTheme.colors.secondary, CircleShape)
                )
            }
            FloatingActionButton(
                onClick = onClick,
                enabled = enabled
            ) {
                Icon(
                    painter = painterResource(Res.drawable.ic_check_32),
                    contentDescription = stringResource(Res.string.ok),
                )
            }
        }
    }
}
