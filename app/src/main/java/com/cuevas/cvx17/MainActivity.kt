package com.cuevas.cvx17

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.selectableGroup
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cuevas.cvx17.ui.theme.CVX17Theme
import com.cuevas.cvx17.ui.theme.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CVX17Theme {
                CVX17App()
            }
        }
    }
}

private enum class AppTab(val label: String, val symbol: String) {
    HOME("Inicio", "⌂"),
    LOCATIONS("Ubicaciones", "◎"),
    ACTIVITY("Actividad", "◷"),
    SETTINGS("Ajustes", "⚙")
}

@Composable
private fun CVX17App() {
    var selectedTab by remember { mutableIntStateOf(0) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CvxBackground)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            AnimatedContent(
                targetState = AppTab.entries[selectedTab],
                transitionSpec = {
                    (fadeIn(spring(stiffness = 420f)) +
                        slideInHorizontally(initialOffsetX = { it / 14 })) togetherWith
                        (fadeOut() + slideOutHorizontally(targetOffsetX = { -it / 14 }))
                },
                label = "screenTransition"
            ) { tab ->
                when (tab) {
                    AppTab.HOME -> HomeScreen()
                    AppTab.LOCATIONS -> LocationsScreen()
                    AppTab.ACTIVITY -> ActivityScreen()
                    AppTab.SETTINGS -> SettingsScreen()
                }
            }
        }

        GlassNavigationBar(
            selectedIndex = selectedTab,
            onSelect = { selectedTab = it },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .windowInsetsPadding(WindowInsets.navigationBars)
                .padding(bottom = 16.dp)
        )
    }
}

@Composable
private fun HomeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp)
            .padding(top = 24.dp, bottom = 116.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = "CVX17",
                    color = CvxText,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.5.sp
                )
                Text(
                    text = "PRIVATE NETWORK",
                    color = CvxMuted,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 2.2.sp
                )
            }
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(CvxSurface)
                    .border(1.dp, CvxBorder, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text("✳", color = CvxAccentSoft, fontSize = 19.sp)
            }
        }

        Spacer(Modifier.height(34.dp))

        Text(
            text = "Tu conexión.\nTus reglas.",
            color = CvxText,
            fontSize = 34.sp,
            lineHeight = 40.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = (-0.8).sp
        )
        Spacer(Modifier.height(9.dp))
        Text(
            text = "Privacidad digital, con una experiencia simple.",
            color = CvxMuted,
            fontSize = 14.sp
        )

        Spacer(Modifier.height(28.dp))

        ConnectionCard()

        Spacer(Modifier.height(18.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            MiniInfoCard(
                modifier = Modifier.weight(1f),
                eyebrow = "UBICACIÓN",
                title = "Sin elegir",
                detail = "Servidor"
            )
            MiniInfoCard(
                modifier = Modifier.weight(1f),
                eyebrow = "PROTOCOLO",
                title = "WireGuard",
                detail = "Preparado para integrar"
            )
        }

        Spacer(Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Tu privacidad", color = CvxText, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
            Text("CVX17 CORE", color = CvxMuted, fontSize = 9.sp, letterSpacing = 1.5.sp)
        }
        Spacer(Modifier.height(12.dp))
        Surface(
            color = CvxSurface,
            shape = RoundedCornerShape(22.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, CvxBorder)
        ) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(15.dp)) {
                FeatureLine("◈", "Cifrado de extremo a extremo", "Protección mediante WireGuard al conectar")
                FeatureLine("⌁", "DNS privado", "Configuración disponible próximamente")
                FeatureLine("◷", "Sin registros falsos", "Las métricas aparecerán cuando exista tráfico real")
            }
        }
    }
}

@Composable
private fun ConnectionCard() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(30.dp))
            .background(
                Brush.linearGradient(
                    listOf(CvxSurface, CvxBackground, CvxSurface)
                )
            )
            .border(1.dp, CvxBorder, RoundedCornerShape(30.dp))
            .padding(22.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("ESTADO DE CONEXIÓN", color = CvxText.copy(alpha = 0.72f), fontSize = 9.sp, letterSpacing = 1.6.sp, fontWeight = FontWeight.Bold)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(6.dp).clip(CircleShape).background(CvxAccent))
                Spacer(Modifier.width(6.dp))
                Text("EN CONFIGURACIÓN", color = CvxAccent, fontSize = 8.sp, letterSpacing = 1.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(Modifier.height(28.dp))

        Box(
            modifier = Modifier
                .size(142.dp)
                .clip(CircleShape)
                .background(CvxBackground)
                .border(1.dp, CvxAccent.copy(alpha = 0.55f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(112.dp)
                    .clip(CircleShape)
                    .background(CvxAccent.copy(alpha = 0.18f))
                    .border(1.dp, CvxAccent.copy(alpha = 0.55f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text("⏻", color = CvxText, fontSize = 48.sp, fontWeight = FontWeight.Light)
            }
        }

        Spacer(Modifier.height(22.dp))
        Text("Tu privacidad está en pausa", color = CvxText, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(7.dp))
        Text(
            "Configura el servidor para activar\nuna conexión VPN segura.",
            color = CvxText.copy(alpha = 0.68f),
            fontSize = 12.sp,
            lineHeight = 18.sp,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(22.dp))
        Button(
            onClick = { },
            enabled = false,
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(17.dp),
            colors = ButtonDefaults.buttonColors(
                disabledContainerColor = CvxAccent,
                disabledContentColor = CvxText
            )
        ) {
            Text("Conexión próximamente", fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
        }
        Spacer(Modifier.height(12.dp))
        Text("La conexión real se habilitará al integrar WireGuard.", color = CvxText.copy(alpha = 0.48f), fontSize = 10.sp, textAlign = TextAlign.Center)
    }
}

@Composable
private fun MiniInfoCard(
    modifier: Modifier = Modifier,
    eyebrow: String,
    title: String,
    detail: String
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(21.dp))
            .background(CvxSurface)
            .border(1.dp, CvxBorder, RoundedCornerShape(21.dp))
            .padding(16.dp)
    ) {
        Text(eyebrow, color = CvxMuted, fontSize = 9.sp, letterSpacing = 1.2.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        Text(title, color = CvxText, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(4.dp))
        Text(detail, color = CvxMuted, fontSize = 10.sp, lineHeight = 14.sp)
    }
}

@Composable
private fun FeatureLine(symbol: String, title: String, subtitle: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(RoundedCornerShape(13.dp))
                .background(CvxAccent.copy(alpha = 0.22f)),
            contentAlignment = Alignment.Center
        ) {
            Text(symbol, color = CvxAccentSoft, fontSize = 17.sp)
        }
        Spacer(Modifier.width(12.dp))
        Column {
            Text(title, color = CvxText, fontSize = 12.sp, fontWeight = FontWeight.Medium)
            Spacer(Modifier.height(3.dp))
            Text(subtitle, color = CvxMuted, fontSize = 10.sp)
        }
    }
}

@Composable
private fun LocationsScreen() {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp).padding(top = 30.dp, bottom = 120.dp)
    ) {
        ScreenHeading("Ubicaciones", "Elige desde dónde quieres proteger tu conexión.")
        Spacer(Modifier.height(24.dp))
        Surface(
            color = CvxSurface,
            shape = RoundedCornerShape(22.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, CvxBorder)
        ) {
            Column(Modifier.padding(18.dp)) {
                Text("PRÓXIMAMENTE", color = CvxAccentSoft, fontSize = 9.sp, letterSpacing = 1.6.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(10.dp))
                Text("Tu red de servidores", color = CvxText, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(7.dp))
                Text("Aquí aparecerán únicamente ubicaciones configuradas y verificadas. No mostraremos países, latencias ni disponibilidad inventada.", color = CvxMuted, fontSize = 12.sp, lineHeight = 18.sp)
            }
        }
        Spacer(Modifier.height(16.dp))
        Text("SELECCIÓN INTELIGENTE", color = CvxMuted, fontSize = 9.sp, letterSpacing = 1.5.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        InfoRow("◎", "Mejor ubicación", "Se calculará con pruebas reales de latencia")
    }
}

@Composable
private fun ActivityScreen() {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp).padding(top = 30.dp, bottom = 120.dp)
    ) {
        ScreenHeading("Actividad", "Tu uso de red, claro y sin números inventados.")
        Spacer(Modifier.height(24.dp))
        Surface(
            color = CvxSurface,
            shape = RoundedCornerShape(24.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, CvxBorder)
        ) {
            Column(
                Modifier.fillMaxWidth().padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("◷", color = CvxAccentSoft, fontSize = 34.sp)
                Spacer(Modifier.height(12.dp))
                Text("Aún no hay actividad", color = CvxText, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(7.dp))
                Text("Cuando la VPN esté conectada, aquí verás duración de sesión, datos transferidos y eventos reales.", color = CvxMuted, fontSize = 12.sp, lineHeight = 18.sp, textAlign = TextAlign.Center)
            }
        }
    }
}

@Composable
private fun SettingsScreen() {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp).padding(top = 30.dp, bottom = 120.dp)
    ) {
        ScreenHeading("Ajustes", "Ajusta CVX17 a tu manera.")
        Spacer(Modifier.height(24.dp))
        Text("SEGURIDAD Y RED", color = CvxMuted, fontSize = 9.sp, letterSpacing = 1.5.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        InfoRow("◇", "DNS privado", "Opciones de DNS seguro próximamente")
        Spacer(Modifier.height(10.dp))
        InfoRow("⌘", "Protocolo", "WireGuard")
        Spacer(Modifier.height(10.dp))
        InfoRow("◉", "Acerca de CVX17", "Your network. Your rules.")
        Spacer(Modifier.height(24.dp))
        Text("VERSIÓN 1.0 · PREVIEW", color = CvxMuted, fontSize = 9.sp, letterSpacing = 1.3.sp)
    }
}

@Composable
private fun ScreenHeading(title: String, subtitle: String) {
    Text(title, color = CvxText, fontSize = 30.sp, fontWeight = FontWeight.SemiBold, letterSpacing = (-0.6).sp)
    Spacer(Modifier.height(8.dp))
    Text(subtitle, color = CvxMuted, fontSize = 13.sp, lineHeight = 19.sp)
}

@Composable
private fun InfoRow(symbol: String, title: String, subtitle: String) {
    Row(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(18.dp))
            .background(CvxSurface).border(1.dp, CvxBorder, RoundedCornerShape(18.dp))
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier.size(38.dp).clip(RoundedCornerShape(13.dp)).background(CvxAccent.copy(alpha = 0.2f)),
            contentAlignment = Alignment.Center
        ) { Text(symbol, color = CvxAccentSoft, fontSize = 17.sp) }
        Spacer(Modifier.width(12.dp))
        Column {
            Text(title, color = CvxText, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(3.dp))
            Text(subtitle, color = CvxMuted, fontSize = 10.sp)
        }
    }
}

@Composable
private fun GlassNavigationBar(
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .wrapContentWidth()
            .clip(CircleShape)
            .background(Color(0xF21F2937))
            .border(1.dp, CvxBorder, CircleShape)
            .semantics { selectableGroup() }
            .padding(6.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        AppTab.entries.forEachIndexed { index, tab ->
            val selected = selectedIndex == index
            val tint by animateColorAsState(
                targetValue = if (selected) CvxText else CvxMuted,
                animationSpec = spring(stiffness = 500f),
                label = "tabTint"
            )
            val iconScale by animateFloatAsState(
                targetValue = if (selected) 1.16f else 1f,
                animationSpec = spring(dampingRatio = 0.48f, stiffness = 420f),
                label = "tabIconScale"
            )
            val iconRotation by animateFloatAsState(
                targetValue = if (selected) 12f else 0f,
                animationSpec = spring(dampingRatio = 0.42f, stiffness = 380f),
                label = "tabIconRotation"
            )

            Row(
                modifier = Modifier
                    .sizeIn(minWidth = 48.dp, minHeight = 48.dp)
                    .clip(CircleShape)
                    .background(if (selected) CvxAccent else Color.Transparent)
                    .semantics {
                        contentDescription = tab.label
                        this.selected = selected
                    }
                    .clickable(role = Role.Tab) { onSelect(index) }
                    .padding(horizontal = if (selected) 15.dp else 13.dp, vertical = 11.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = tab.symbol,
                    color = if (selected) Color.White else tint,
                    fontSize = 18.sp,
                    lineHeight = 20.sp,
                    modifier = Modifier
                        .scale(iconScale)
                        .rotate(if (selected) iconRotation else 0f)
                )
                androidx.compose.animation.AnimatedVisibility(
                    visible = selected,
                    enter = fadeIn() + androidx.compose.animation.expandHorizontally(),
                    exit = fadeOut() + androidx.compose.animation.shrinkHorizontally()
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Spacer(Modifier.width(7.dp))
                        Text(
                            text = tab.label,
                            color = Color.White,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}
