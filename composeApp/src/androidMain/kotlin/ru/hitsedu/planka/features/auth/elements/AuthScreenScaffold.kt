package ru.hitsedu.planka.features.auth.elements

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.BoxWithConstraintsScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.min
import ru.hitsedu.planka.features.elements.PlankaScreenBackground
import ru.hitsedu.planka.core.theme.PlankaFonts

private val PanelBackground = Brush.verticalGradient(
    colors = listOf(
        Color(0x992F3450),
        Color(0x800B1B3A),
    )
)

private val PanelStroke = Color.White.copy(alpha = 0.6f)

@Composable
internal fun AuthScreenScaffold(
    title: String,
    titleTopSpacer: Dp,
    artwork: @Composable BoxWithConstraintsScope.() -> Unit,
    content: @Composable ColumnScope.() -> Unit,
) {
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(PlankaScreenBackground)
            .padding(WindowInsets.safeDrawing.asPaddingValues()),
    ) {
        Text(
            text = "Planka",
            color = Color.White,
            fontFamily = PlankaFonts.Syncopate,
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(start = 14.dp, top = 18.dp),
        )

        artwork()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 8.dp),
            verticalArrangement = Arrangement.Bottom,
        ) {
            Spacer(Modifier.height(titleTopSpacer))
            Text(
                text = title,
                color = Color.White,
                fontFamily = PlankaFonts.Raleway,
                fontSize = 48.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 8.dp, bottom = 12.dp),
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(width = 2.dp, color = PanelStroke, shape = RoundedCornerShape(32.dp))
                    .clip(RoundedCornerShape(32.dp))
                    .background(PanelBackground)
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                content = content,
            )
            Spacer(Modifier.height(8.dp))
        }
    }
}

@Composable
internal fun AuthArtwork(
    imageRes: Int,
    width: Dp,
    modifier: Modifier = Modifier,
) {
    val painter = androidx.compose.ui.res.painterResource(imageRes)
    val intrinsicSize = painter.intrinsicSize
    val aspectRatio = if (intrinsicSize.width > 0f && intrinsicSize.height > 0f) {
        intrinsicSize.width / intrinsicSize.height
    } else {
        1f
    }

    Image(
        painter = painter,
        contentDescription = null,
        contentScale = ContentScale.Fit,
        modifier = modifier
            .requiredWidth(width)
            .aspectRatio(aspectRatio),
    )
}

internal fun iosArtworkWidth(screenWidth: Dp): Dp =
    min(screenWidth.value * 0.85f, 450f).dp
