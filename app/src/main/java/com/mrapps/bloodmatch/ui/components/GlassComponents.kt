package com.mrapps.bloodmatch.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mrapps.bloodmatch.ui.theme.BloodRed
import com.mrapps.bloodmatch.ui.theme.BloodRedDark

// Glassmorphic color palette and shape definitions
val GlassWhiteSurface = Color.White.copy(alpha = 0.68f)
val GlassCardShape = RoundedCornerShape(28.dp)
val GlassInputShape = RoundedCornerShape(20.dp)
val GlassButtonShape = RoundedCornerShape(24.dp)

/**
 * Ambient background with vibrant gradient blobs creating a liquid refraction glass effect.
 */
@Composable
fun GlassBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        Color(0xFFFFF0F2),
                        Color(0xFFFFE3E8),
                        Color(0xFFF7D6DF),
                        Color(0xFFEADBFE)
                    )
                )
            )
    ) {
        // Ambient background color blobs for depth and translucent glass shine
        Box(
            modifier = Modifier
                .offset(x = (-50).dp, y = (-40).dp)
                .size(280.dp)
                .clip(CircleShape)
                .background(Color(0xFFFF5252).copy(alpha = 0.45f))
                .blur(70.dp)
        )
        Box(
            modifier = Modifier
                .offset(x = 220.dp, y = 80.dp)
                .size(320.dp)
                .clip(CircleShape)
                .background(Color(0xFFB00020).copy(alpha = 0.35f))
                .blur(90.dp)
        )
        Box(
            modifier = Modifier
                .offset(x = (-70).dp, y = 520.dp)
                .size(340.dp)
                .clip(CircleShape)
                .background(Color(0xFF7C4DFF).copy(alpha = 0.25f))
                .blur(85.dp)
        )
        Box(
            modifier = Modifier
                .offset(x = 180.dp, y = 600.dp)
                .size(260.dp)
                .clip(CircleShape)
                .background(Color(0xFFFF8A80).copy(alpha = 0.50f))
                .blur(65.dp)
        )

        content()
    }
}

/**
 * Frosted Glass Card container with translucent background, white border stroke, and soft shadow.
 */
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    shape: Shape = GlassCardShape,
    elevation: Dp = 8.dp,
    contentPadding: PaddingValues = PaddingValues(24.dp),
    content: @Composable ColumnScope.() -> Unit,
) {
    Surface(
        modifier = modifier
            .shadow(
                elevation = elevation,
                shape = shape,
                ambientColor = Color(0x33B00020),
                spotColor = Color(0x22000000)
            )
            .border(
                border = BorderStroke(
                    1.5.dp,
                    Brush.linearGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.85f),
                            Color.White.copy(alpha = 0.30f),
                            Color(0xFFFF8A80).copy(alpha = 0.35f)
                        )
                    )
                ),
                shape = shape
            ),
        shape = shape,
        color = GlassWhiteSurface,
        tonalElevation = 0.dp
    ) {
        Column(
            modifier = Modifier.padding(contentPadding),
            content = content
        )
    }
}

/**
 * Modern Frosted Glass Outlined TextField with custom leading/trailing icons and smooth colors.
 */
@Composable
fun GlassTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    singleLine: Boolean = true,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    isError: Boolean = false,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        singleLine = singleLine,
        visualTransformation = visualTransformation,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        isError = isError,
        leadingIcon = leadingIcon?.let { icon ->
            { Icon(icon, contentDescription = null, tint = BloodRedDark) }
        },
        trailingIcon = trailingIcon,
        shape = GlassInputShape,
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = Color.White.copy(alpha = 0.75f),
            unfocusedContainerColor = Color.White.copy(alpha = 0.55f),
            disabledContainerColor = Color.White.copy(alpha = 0.35f),
            focusedBorderColor = BloodRed,
            unfocusedBorderColor = Color.White.copy(alpha = 0.8f),
            focusedLabelColor = BloodRedDark,
            unfocusedLabelColor = Color(0xFF6B3A3A),
            focusedLeadingIconColor = BloodRed,
            unfocusedLeadingIconColor = BloodRedDark.copy(alpha = 0.7f),
            focusedTrailingIconColor = BloodRed,
            unfocusedTrailingIconColor = BloodRedDark.copy(alpha = 0.7f),
            cursorColor = BloodRed,
            focusedTextColor = Color(0xFF2C0B0B),
            unfocusedTextColor = Color(0xFF2C0B0B)
        ),
        modifier = modifier
            .fillMaxWidth()
            .shadow(2.dp, GlassInputShape, ambientColor = Color(0x10000000))
    )
}

/**
 * Modern Glass Button with gradient fill, rounded corners, and sleek loading state.
 */
@Composable
fun GlassPrimaryButton(
    onClick: () -> Unit,
    text: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isLoading: Boolean = false,
    icon: ImageVector? = null,
) {
    val gradient = if (enabled) {
        Brush.horizontalGradient(
            colors = listOf(
                Color(0xFFD32F2F),
                Color(0xFFB00020),
                Color(0xFF880E4F)
            )
        )
    } else {
        Brush.horizontalGradient(
            colors = listOf(
                Color(0xFFE5A3A8),
                Color(0xFFD89398)
            )
        )
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp)
            .shadow(
                elevation = if (enabled) 10.dp else 0.dp,
                shape = GlassButtonShape,
                spotColor = Color(0x40B00020),
                ambientColor = Color(0x20B00020)
            )
            .clip(GlassButtonShape)
            .background(gradient)
            .border(
                border = BorderStroke(
                    1.dp,
                    if (enabled) Color.White.copy(alpha = 0.4f) else Color.Transparent
                ),
                shape = GlassButtonShape
            )
            .clickable(
                enabled = enabled && !isLoading,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    color = Color.White,
                    strokeWidth = 2.5.dp
                )
            } else {
                if (icon != null) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                }
                Text(
                    text = text,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.5.sp
                    ),
                    color = if (enabled) Color.White else Color.White.copy(alpha = 0.7f)
                )
            }
        }
    }
}
