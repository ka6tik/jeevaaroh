package com.nivora.app.ui.onboarding.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FitnessCenter
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Restaurant
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nivora.app.ui.components.NivoraPrimaryButton
import com.nivora.app.ui.components.NivoraSecondaryButton

private val BgTop    = Color(0xFF0D1A2E)
private val BgBottom = Color(0xFF0A1220)
private val Green    = Color(0xFF4CAF50)
private val DarkGreen = Color(0xFF2E7D32)
private val Teal     = Color(0xFF26C6A2)
private val GoldStar = Color(0xFFFFD700)
private val White    = Color.White

@Composable
fun WelcomeScreen(
    onGetStarted: () -> Unit,
    onAlreadyHaveAccount: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(BgTop, BgBottom)))
    ) {
        Column(
            modifier            = Modifier.fillMaxSize().padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Spacer(Modifier.height(56.dp))

            // ── Logo mark ────────────────────────────────────────────────
            Box(contentAlignment = Alignment.Center, modifier = Modifier.size(120.dp)) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = size.width
                    val h = size.height
                    val cx = w / 2f
                    val cy = h / 2f
                    val r  = w * 0.42f

                    // Outer arc (circle, open at bottom)
                    drawArc(
                        color      = White,
                        startAngle = -200f,
                        sweepAngle = 290f,
                        useCenter  = false,
                        style      = Stroke(width = w * 0.045f, cap = StrokeCap.Round),
                        topLeft    = Offset(cx - r, cy - r),
                        size       = androidx.compose.ui.geometry.Size(r * 2, r * 2)
                    )

                    // Person head
                    val headR = w * 0.07f
                    val headCy = cy - r * 0.60f
                    drawCircle(color = White, radius = headR, center = Offset(cx, headCy))

                    // Person body — arms raised right
                    val body = Path().apply {
                        // torso
                        moveTo(cx, headCy + headR)
                        lineTo(cx, cy + r * 0.10f)
                        // right arm up toward star
                        moveTo(cx, cy - r * 0.15f)
                        lineTo(cx + r * 0.60f, cy - r * 0.60f)
                        // left arm down
                        moveTo(cx, cy - r * 0.15f)
                        lineTo(cx - r * 0.40f, cy + r * 0.10f)
                        // legs
                        moveTo(cx, cy + r * 0.10f)
                        lineTo(cx - r * 0.20f, cy + r * 0.60f)
                        moveTo(cx, cy + r * 0.10f)
                        lineTo(cx + r * 0.20f, cy + r * 0.60f)
                    }
                    drawPath(body, color = White, style = Stroke(width = w * 0.040f, cap = StrokeCap.Round))

                    // Leaf (lower left of person)
                    val leafPath = Path().apply {
                        val lx = cx - r * 0.15f
                        val ly = cy + r * 0.20f
                        moveTo(lx, ly)
                        cubicTo(lx - r * 0.60f, ly - r * 0.50f, lx - r * 0.80f, ly + r * 0.20f, lx, ly + r * 0.55f)
                        cubicTo(lx + r * 0.10f, ly + r * 0.20f, lx + r * 0.05f, ly + r * 0.05f, lx, ly)
                        close()
                    }
                    drawPath(leafPath, color = DarkGreen)
                    drawPath(leafPath, color = Green, style = Stroke(width = w * 0.025f))

                    // Gold star at tip of raised hand
                    val starX = cx + r * 0.60f
                    val starY = cy - r * 0.60f
                    val sr    = w * 0.06f
                    val star  = Path().apply {
                        for (i in 0 until 5) {
                            val outerAngle = Math.toRadians(-90.0 + i * 72.0)
                            val innerAngle = Math.toRadians(-90.0 + i * 72.0 + 36.0)
                            val ox = (starX + sr * kotlin.math.cos(outerAngle)).toFloat()
                            val oy = (starY + sr * kotlin.math.sin(outerAngle)).toFloat()
                            val ix = (starX + sr * 0.4f * kotlin.math.cos(innerAngle)).toFloat()
                            val iy = (starY + sr * 0.4f * kotlin.math.sin(innerAngle)).toFloat()
                            if (i == 0) moveTo(ox, oy) else lineTo(ox, oy)
                            lineTo(ix, iy)
                        }
                        close()
                    }
                    drawPath(star, color = GoldStar)
                }
            }

            Spacer(Modifier.height(16.dp))

            // ── NIVORA wordmark ─────────────────────────────────────────
            Text(
                text = buildAnnotatedString {
                    withStyle(SpanStyle(color = White, fontWeight = FontWeight.Black,
                        fontSize = 52.sp, letterSpacing = 3.sp)) { append("NIV") }
                    withStyle(SpanStyle(color = Green, fontWeight = FontWeight.Black,
                        fontSize = 52.sp, letterSpacing = 3.sp)) { append("O") }
                    withStyle(SpanStyle(color = White, fontWeight = FontWeight.Black,
                        fontSize = 52.sp, letterSpacing = 3.sp)) { append("RA") }
                }
            )

            // ── Tagline ─────────────────────────────────────────────────
            Text(
                text = buildAnnotatedString {
                    append("Your Health. Your Journey. ")
                    withStyle(SpanStyle(color = GoldStar, fontStyle = FontStyle.Italic)) {
                        append("Your Tomorrow.")
                    }
                },
                style     = MaterialTheme.typography.bodyMedium,
                color     = White.copy(alpha = 0.85f),
                textAlign = TextAlign.Center
            )

            // Golden underline accent
            Canvas(modifier = Modifier.width(120.dp).height(3.dp)) {
                drawLine(
                    color       = GoldStar,
                    start       = Offset(0f, size.height / 2),
                    end         = Offset(size.width, size.height / 2),
                    strokeWidth = 3f,
                    cap         = StrokeCap.Round
                )
            }

            Spacer(Modifier.height(24.dp))

            // ── Feature icons row ────────────────────────────────────────
            @Suppress("LocalVariableName")
            val featureItems: List<Pair<androidx.compose.ui.graphics.vector.ImageVector, String>> = listOf(
                Pair(Icons.Outlined.Restaurant,    "Eat\nHealthy"),
                Pair(Icons.Outlined.FitnessCenter, "Stay\nActive"),
                Pair(Icons.Outlined.FavoriteBorder,"Track\nHealth"),
                Pair(Icons.Outlined.EmojiEvents,   "Achieve\nGoals")
            )
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                featureItems.forEach { (icon, label) ->
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color.White.copy(alpha = 0.08f)
                        ) {
                            Icon(
                                imageVector     = icon,
                                contentDescription = label,
                                tint     = GoldStar,
                                modifier = Modifier.padding(10.dp).size(24.dp)
                            )
                        }
                        Text(
                            label,
                            style     = MaterialTheme.typography.labelSmall,
                            color     = White.copy(alpha = 0.75f),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            Spacer(Modifier.height(24.dp))

            // ── Script tagline ───────────────────────────────────────────
            Text(
                text = buildAnnotatedString {
                    withStyle(SpanStyle(color = Green, fontStyle = FontStyle.Italic,
                        fontWeight = FontWeight.SemiBold, fontSize = 20.sp)) {
                        append("A Healthier You,\nA Happier Life")
                    }
                },
                style     = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(24.dp))

            // ── Buttons ──────────────────────────────────────────────────
            NivoraPrimaryButton(text = "Get started", onClick = onGetStarted)
            Spacer(Modifier.height(12.dp))
            NivoraSecondaryButton(text = "I already have an account", onClick = onAlreadyHaveAccount)

            Spacer(Modifier.height(24.dp))

            // ── Footer ───────────────────────────────────────────────────
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = buildAnnotatedString {
                        append("Developed by ")
                        withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = Green)) {
                            append("Ka6tik")
                        }
                    },
                    style = MaterialTheme.typography.labelMedium,
                    color = White.copy(alpha = 0.5f)
                )
                Text(
                    "This app does not provide medical advice.",
                    style     = MaterialTheme.typography.labelSmall,
                    color     = White.copy(alpha = 0.35f),
                    textAlign = TextAlign.Center
                )
            }

            Spacer(Modifier.height(24.dp))
        }
    }
}
