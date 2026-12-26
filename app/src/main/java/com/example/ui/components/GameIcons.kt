package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.data.BuildingType

/**
 * Khalifa World 4.0 Custom Procedural Game Iconography.
 * Replaces generic emoji placeholders with crisp, DPI-independent vector game art
 * harmonized with our Emerald, Turquoise, Warm Sandstone, and Gold Dinar palette.
 */

@Composable
fun DinarCoinIcon(size: Dp = 18.dp, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.size(size)) {
        val r = this.size.minDimension / 2f
        val c = Offset(this.size.width / 2f, this.size.height / 2f)
        drawCircle(
            brush = Brush.radialGradient(
                listOf(Color(0xFFFFF0A8), Color(0xFFE7B138), Color(0xFFB57B18)),
                center = Offset(c.x - r * 0.25f, c.y - r * 0.25f),
                radius = r * 1.3f
            ),
            radius = r * 0.94f,
            center = c
        )
        drawCircle(Color(0xFF915E0E), r * 0.94f, c, style = Stroke(width = r * 0.14f))
        drawCircle(Color(0xFFFFF7D1).copy(alpha = 0.7f), r * 0.68f, c, style = Stroke(width = r * 0.08f))
        // 8-point Rub el Hizb star stamp
        val s = r * 0.62f
        val tl = Offset(c.x - s / 2f, c.y - s / 2f)
        drawRect(Color(0xFF9A640E), tl, Size(s, s), style = Stroke(width = r * 0.10f))
        rotate(45f, c) {
            drawRect(Color(0xFF9A640E), tl, Size(s, s), style = Stroke(width = r * 0.10f))
        }
    }
}

@Composable
fun CedarWoodIcon(size: Dp = 18.dp, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        // Bundled warm cedar logs
        drawRoundRect(
            brush = Brush.verticalGradient(listOf(Color(0xFFB57B48), Color(0xFF7D4E2A))),
            topLeft = Offset(w * 0.08f, h * 0.36f),
            size = Size(w * 0.84f, h * 0.36f),
            cornerRadius = CornerRadius(h * 0.18f)
        )
        drawRoundRect(
            brush = Brush.verticalGradient(listOf(Color(0xFFC88D56), Color(0xFF8F5B32))),
            topLeft = Offset(w * 0.16f, h * 0.18f),
            size = Size(w * 0.68f, h * 0.30f),
            cornerRadius = CornerRadius(h * 0.15f)
        )
        // Cut wood ring endcap
        drawCircle(Color(0xFFEBD0A4), h * 0.15f, Offset(w * 0.78f, h * 0.54f))
        drawCircle(Color(0xFF8B5830), h * 0.15f, Offset(w * 0.78f, h * 0.54f), style = Stroke(width = w * 0.06f))
        drawCircle(Color(0xFFAF7542), h * 0.07f, Offset(w * 0.78f, h * 0.54f), style = Stroke(width = w * 0.04f))
        // Rope tie
        drawLine(Color(0xFFD79B2A), Offset(w * 0.46f, h * 0.16f), Offset(w * 0.46f, h * 0.76f), strokeWidth = w * 0.09f, cap = StrokeCap.Round)
    }
}

@Composable
fun EmeraldSeedIcon(size: Dp = 18.dp, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        // Sprouting emerald twin leaves
        val leftLeaf = Path().apply {
            moveTo(w * 0.50f, h * 0.78f)
            quadraticTo(w * 0.12f, h * 0.56f, w * 0.18f, h * 0.22f)
            quadraticTo(w * 0.48f, h * 0.26f, w * 0.50f, h * 0.64f)
            close()
        }
        val rightLeaf = Path().apply {
            moveTo(w * 0.50f, h * 0.78f)
            quadraticTo(w * 0.88f, h * 0.54f, w * 0.82f, h * 0.18f)
            quadraticTo(w * 0.52f, h * 0.24f, w * 0.50f, h * 0.64f)
            close()
        }
        drawPath(leftLeaf, Color(0xFF3E8E4C))
        drawPath(rightLeaf, Color(0xFF69B556))
        drawLine(Color(0xFF156E55), Offset(w * 0.50f, h * 0.88f), Offset(w * 0.50f, h * 0.52f), strokeWidth = w * 0.10f, cap = StrokeCap.Round)
    }
}

@Composable
fun ClayBrickIcon(size: Dp = 18.dp, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        // Warm terracotta / sandstone isometric brick
        val top = Path().apply {
            moveTo(w * 0.50f, h * 0.14f)
            lineTo(w * 0.90f, h * 0.36f)
            lineTo(w * 0.50f, h * 0.58f)
            lineTo(w * 0.10f, h * 0.36f)
            close()
        }
        val left = Path().apply {
            moveTo(w * 0.10f, h * 0.36f)
            lineTo(w * 0.50f, h * 0.58f)
            lineTo(w * 0.50f, h * 0.84f)
            lineTo(w * 0.10f, h * 0.62f)
            close()
        }
        val right = Path().apply {
            moveTo(w * 0.90f, h * 0.36f)
            lineTo(w * 0.50f, h * 0.58f)
            lineTo(w * 0.50f, h * 0.84f)
            lineTo(w * 0.90f, h * 0.62f)
            close()
        }
        drawPath(top, Color(0xFFE8A776))
        drawPath(left, Color(0xFFC97848))
        drawPath(right, Color(0xFF9E5630))
    }
}

@Composable
fun ExplorerStarIcon(size: Dp = 18.dp, tint: Color = Color(0xFFF3C65F), modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.size(size)) {
        val c = Offset(this.size.width / 2f, this.size.height / 2f)
        val r = this.size.minDimension * 0.44f
        val s = r * 1.32f
        val tl = Offset(c.x - s / 2f, c.y - s / 2f)
        drawRect(tint, tl, Size(s, s))
        rotate(45f, c) {
            drawRect(tint, tl, Size(s, s))
        }
        drawCircle(Color(0xFFFFF8DF), r * 0.34f, c)
    }
}

@Composable
fun BuildingMiniatureIcon(type: BuildingType, size: Dp = 36.dp, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.size(size)) {
        drawMiniatureBuilding(type, this.size.width, this.size.height)
    }
}

private fun DrawScope.drawMiniatureBuilding(type: BuildingType, w: Float, h: Float) {
    // Soft ground shadow
    drawOval(Color(0x240F382B), Offset(w * 0.14f, h * 0.72f), Size(w * 0.72f, h * 0.22f))
    when (type) {
        BuildingType.HOME, BuildingType.LIBRARY_NOOK, BuildingType.WORKSHOP, BuildingType.PAVILION -> {
            val domeColor = when (type) {
                BuildingType.LIBRARY_NOOK -> Color(0xFF2E6B8A)
                BuildingType.WORKSHOP -> Color(0xFFB8673D)
                BuildingType.PAVILION -> Color(0xFF6F539A)
                else -> Color(0xFF219690)
            }
            // Sandstone base
            drawRoundRect(Color(0xFFF6E7CA), Offset(w * 0.22f, h * 0.42f), Size(w * 0.56f, h * 0.40f), CornerRadius(w * 0.08f))
            // Mosaic band
            drawRect(domeColor, Offset(w * 0.22f, h * 0.42f), Size(w * 0.56f, h * 0.09f))
            // Dome
            drawCircle(domeColor, w * 0.24f, Offset(w * 0.50f, h * 0.38f))
            drawCircle(Color(0xFFF3C65F), w * 0.055f, Offset(w * 0.50f, h * 0.12f))
            // Arched doorway
            drawRoundRect(Color(0xFF82522D), Offset(w * 0.41f, h * 0.56f), Size(w * 0.18f, h * 0.26f), CornerRadius(w * 0.09f))
        }
        BuildingType.BAKERY_STALL -> {
            drawRoundRect(Color(0xFFA06C42), Offset(w * 0.18f, h * 0.50f), Size(w * 0.64f, h * 0.30f), CornerRadius(w * 0.07f))
            val stripes = listOf(Color(0xFF219690), Color(0xFFFBF3DF), Color(0xFFD85B45), Color(0xFFF3C65F))
            val sw = (w * 0.74f) / stripes.size
            stripes.forEachIndexed { idx, col ->
                drawRoundRect(col, Offset(w * 0.13f + idx * sw, h * 0.22f), Size(sw, h * 0.28f), CornerRadius(w * 0.04f))
            }
        }
        BuildingType.FRUIT_TREE -> {
            drawRoundRect(Color(0xFF7D5636), Offset(w * 0.44f, h * 0.46f), Size(w * 0.12f, h * 0.36f), CornerRadius(w * 0.04f))
            drawCircle(Color(0xFF5D9640), w * 0.24f, Offset(w * 0.50f, h * 0.34f))
            drawCircle(Color(0xFF7BB356), w * 0.16f, Offset(w * 0.34f, h * 0.42f))
            drawCircle(Color(0xFF8EC26C), w * 0.16f, Offset(w * 0.66f, h * 0.42f))
            drawCircle(Color(0xFFE7B650), w * 0.05f, Offset(w * 0.44f, h * 0.32f))
            drawCircle(Color(0xFFE7B650), w * 0.05f, Offset(w * 0.58f, h * 0.40f))
        }
        BuildingType.FOUNTAIN, BuildingType.WATER_WELL -> {
            drawOval(Color(0xFFEDE2CC), Offset(w * 0.16f, h * 0.46f), Size(w * 0.68f, h * 0.36f))
            drawOval(Color(0xFF5DC4D4), Offset(w * 0.24f, h * 0.52f), Size(w * 0.52f, h * 0.24f))
            drawCircle(Color.White, w * 0.07f, Offset(w * 0.50f, h * 0.32f))
            drawCircle(Color(0xFFF3C65F), w * 0.06f, Offset(w * 0.50f, h * 0.20f))
        }
        BuildingType.GARDEN_BED, BuildingType.FLOWER_PATCH -> {
            drawRoundRect(Color(0xFF9C6D42), Offset(w * 0.16f, h * 0.48f), Size(w * 0.68f, h * 0.32f), CornerRadius(w * 0.08f))
            drawRoundRect(Color(0xFF6B4828), Offset(w * 0.22f, h * 0.54f), Size(w * 0.56f, h * 0.20f), CornerRadius(w * 0.05f))
            val c1 = if (type == BuildingType.FLOWER_PATCH) Color(0xFFE77F93) else Color(0xFF56A84C)
            val c2 = if (type == BuildingType.FLOWER_PATCH) Color(0xFFF3C65F) else Color(0xFFD94A38)
            drawCircle(c1, w * 0.11f, Offset(w * 0.36f, h * 0.44f))
            drawCircle(c2, w * 0.11f, Offset(w * 0.62f, h * 0.44f))
            drawCircle(Color(0xFF69B556), w * 0.09f, Offset(w * 0.50f, h * 0.36f))
        }
        BuildingType.LANTERN_ARCH -> {
            drawPath(
                Path().apply {
                    moveTo(w * 0.24f, h * 0.80f)
                    lineTo(w * 0.24f, h * 0.36f)
                    quadraticTo(w * 0.50f, h * 0.08f, w * 0.76f, h * 0.36f)
                    lineTo(w * 0.76f, h * 0.80f)
                },
                Color(0xFF156E55),
                style = Stroke(width = w * 0.11f, cap = StrokeCap.Round)
            )
            drawCircle(Color(0x55FFE07D), w * 0.18f, Offset(w * 0.50f, h * 0.44f))
            drawRoundRect(Color(0xFFD79B2A), Offset(w * 0.42f, h * 0.34f), Size(w * 0.16f, h * 0.22f), CornerRadius(w * 0.06f))
        }
        BuildingType.ANIMAL_SHELTER -> {
            drawRoundRect(Color(0xFFF2DEC0), Offset(w * 0.22f, h * 0.44f), Size(w * 0.56f, h * 0.36f), CornerRadius(w * 0.08f))
            drawPath(Path().apply {
                moveTo(w * 0.14f, h * 0.46f); lineTo(w * 0.50f, h * 0.18f); lineTo(w * 0.86f, h * 0.46f); close()
            }, Color(0xFFD79B2A))
            drawRoundRect(Color(0xFF5A402A), Offset(w * 0.40f, h * 0.56f), Size(w * 0.20f, h * 0.24f), CornerRadius(w * 0.09f))
        }
    }
}
