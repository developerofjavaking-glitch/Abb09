package com.example.ui.screens

import android.media.ToneGenerator
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.PrankMode
import kotlinx.coroutines.delay

@Composable
fun MatrixScanScreen(
    onBack: () -> Unit,
    onPlayTone: (Int, Int) -> Unit,
    onLogCompleted: (PrankMode, String, String, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var targetLabel by remember { mutableStateOf("Device Fun Matrix v4") }
    var isScanning by remember { mutableStateOf(false) }
    var progress by remember { mutableFloatStateOf(0f) }
    var completed by remember { mutableStateOf(false) }
    val terminalLogs = remember {
        mutableStateListOf(
            "[READY] Classic Retro Terminal initialized (100% Offline)",
            "[INFO] Zero network sockets · Pure local visual simulation"
        )
    }

    val matrixTick by rememberInfiniteTransition(label = "matrix_rain").animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(3200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "rain_tick"
    )

    val scriptSteps = remember {
        listOf(
            "[01/08] Booting retro phosphor display...",
            "[02/08] Calibrating champagne gold shader grid...",
            "[03/08] Checking local fun entropy: 99.8%...",
            "[04/08] Compiling harmless prank confetti buffer...",
            "[05/08] Simulating retro cyber radar sweep...",
            "[06/08] Verifying zero external network calls: PASS",
            "[07/08] Polishing classic obsidian finish...",
            "[08/08] GOTCHA! Pure local visual prank complete!"
        )
    }

    LaunchedEffect(isScanning) {
        if (isScanning) {
            completed = false
            progress = 0f
            terminalLogs.clear()
            terminalLogs.add("[START] Target label: ${targetLabel.ifBlank { "Friend's Screen" }}")
            scriptSteps.forEachIndexed { idx, line ->
                if (!isScanning) return@LaunchedEffect
                delay(550)
                terminalLogs.add(line)
                progress = (idx + 1) / scriptSteps.size.toFloat()
                onPlayTone(ToneGenerator.TONE_PROP_BEEP, 70)
            }
            isScanning = false
            completed = true
            onPlayTone(ToneGenerator.TONE_PROP_ACK, 220)
            onLogCompleted(
                PrankMode.MATRIX_SCAN,
                "Retro Matrix Scan",
                targetLabel.ifBlank { "Device Fun Matrix" },
                5
            )
        }
    }

    val emerald = MaterialTheme.colorScheme.secondary
    val gold = MaterialTheme.colorScheme.primary

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val columns = 18
            val colWidth = size.width / columns
            for (c in 0 until columns) {
                val offset = ((matrixTick + (c * 0.13f)) % 1f) * size.height
                val color = if (c % 3 == 0) gold.copy(alpha = 0.14f) else emerald.copy(alpha = 0.12f)
                for (dot in 0..5) {
                    val y = (offset - dot * 26f + size.height) % size.height
                    drawCircle(
                        color = color.copy(alpha = color.alpha * (1f - dot * 0.15f)),
                        radius = 3.5f,
                        center = Offset(x = c * colWidth + colWidth / 2f, y = y)
                    )
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 620.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("matrix_back")) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = stringResource(id = R.string.cd_back),
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }
                    Column {
                        Text(
                            text = stringResource(id = R.string.mode_matrix_scan_title),
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.tertiary
                        )
                        Text(
                            text = "Harmless retro visual simulation",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                OutlinedTextField(
                    value = targetLabel,
                    onValueChange = { targetLabel = it },
                    label = { Text("Display Label on Terminal") },
                    singleLine = true,
                    enabled = !isScanning,
                    modifier = Modifier.fillMaxWidth()
                )

                Button(
                    onClick = { isScanning = !isScanning },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("matrix_start_stop_button"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isScanning) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.tertiary,
                        contentColor = Color.White
                    )
                ) {
                    Icon(
                        imageVector = if (isScanning) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                        contentDescription = null
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isScanning) "Stop Visual Scan" else "Start Retro Scan",
                        style = MaterialTheme.typography.labelLarge
                    )
                }

                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp),
                    color = if (completed) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )

                if (completed) {
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        shape = MaterialTheme.shapes.medium,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary)
                    ) {
                        Text(
                            text = "Prank Complete! 100% harmless offline visual effect.",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp)
                        )
                    }
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f)),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(terminalLogs) { line ->
                            Text(
                                text = line,
                                style = MaterialTheme.typography.labelMedium,
                                color = if (line.contains("GOTCHA")) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                }
            }
        }
    }
}
