package com.example.ui.screens

import android.media.ToneGenerator
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.CallEnd
import androidx.compose.material.icons.rounded.MicOff
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.PrankDefaults
import com.example.data.PrankMode
import kotlinx.coroutines.delay

private enum class CallStage {
    CONFIG,
    COUNTDOWN,
    RINGING,
    CONNECTED
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FakeCallScreen(
    onBack: () -> Unit,
    onPlayTone: (Int, Int) -> Unit,
    onPulseVibration: () -> Unit,
    onLogCompleted: (PrankMode, String, String, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedPreset by remember { mutableStateOf(PrankDefaults.callerPresets.first()) }
    var customCallerName by remember { mutableStateOf(selectedPreset.name) }
    var customSubtitle by remember { mutableStateOf(selectedPreset.label) }
    var delaySeconds by remember { mutableIntStateOf(0) }
    var stage by remember { mutableStateOf(CallStage.CONFIG) }
    var remainingCountdown by remember { mutableIntStateOf(0) }
    var callSeconds by remember { mutableIntStateOf(0) }
    var muted by remember { mutableStateOf(false) }
    var speakerOn by remember { mutableStateOf(false) }

    LaunchedEffect(stage) {
        when (stage) {
            CallStage.COUNTDOWN -> {
                while (remainingCountdown > 0) {
                    delay(1000)
                    remainingCountdown--
                }
                stage = CallStage.RINGING
            }
            CallStage.RINGING -> {
                while (stage == CallStage.RINGING) {
                    onPlayTone(ToneGenerator.TONE_SUP_RINGTONE, 450)
                    onPulseVibration()
                    delay(1800)
                }
            }
            CallStage.CONNECTED -> {
                callSeconds = 0
                while (stage == CallStage.CONNECTED) {
                    delay(1000)
                    callSeconds++
                }
            }
            CallStage.CONFIG -> Unit
        }
    }

    when (stage) {
        CallStage.CONFIG -> {
            Column(
                modifier = modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 600.dp),
                    verticalArrangement = Arrangement.spacedBy(18.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        IconButton(onClick = onBack, modifier = Modifier.testTag("fake_call_back")) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = stringResource(id = R.string.cd_back),
                                tint = MaterialTheme.colorScheme.onBackground
                            )
                        }
                        Column {
                            Text(
                                text = stringResource(id = R.string.mode_fake_call_title),
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "Purely on-device call screen simulation",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Text(
                        text = "CHOOSE CALLER PRESET",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        PrankDefaults.callerPresets.forEach { preset ->
                            val selected = preset.id == selectedPreset.id
                            FilterChip(
                                selected = selected,
                                onClick = {
                                    selectedPreset = preset
                                    customCallerName = preset.name
                                    customSubtitle = preset.label
                                },
                                label = { Text("${preset.name} (${preset.tag})") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.primary
                                )
                            )
                        }
                    }

                    Card(
                        shape = MaterialTheme.shapes.large,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            OutlinedTextField(
                                value = customCallerName,
                                onValueChange = { customCallerName = it },
                                label = { Text("Display Caller Name") },
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("caller_name_input")
                            )
                            OutlinedTextField(
                                value = customSubtitle,
                                onValueChange = { customSubtitle = it },
                                label = { Text("Caller Label / Tagline") },
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("caller_label_input")
                            )

                            Text(
                                text = "TRIGGER DELAY",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf(0 to "Instant", 5 to "5 sec", 10 to "10 sec").forEach { (sec, label) ->
                                    FilterChip(
                                        selected = delaySeconds == sec,
                                        onClick = { delaySeconds = sec },
                                        label = { Text(label) }
                                    )
                                }
                            }
                        }
                    }

                    Button(
                        onClick = {
                            if (delaySeconds > 0) {
                                remainingCountdown = delaySeconds
                                stage = CallStage.COUNTDOWN
                            } else {
                                stage = CallStage.RINGING
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .testTag("start_fake_call_button"),
                        shape = MaterialTheme.shapes.medium
                    ) {
                        Icon(imageVector = Icons.Rounded.PlayArrow, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Launch Fake Call", style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
        }

        CallStage.COUNTDOWN -> {
            Box(
                modifier = modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    Text(
                        text = "INCOMING CALL IN",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "${remainingCountdown}s",
                        style = MaterialTheme.typography.displaySmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Put your phone on the table to surprise a friend!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    OutlinedButton(onClick = { stage = CallStage.CONFIG }) {
                        Text("Cancel Timer")
                    }
                }
            }
        }

        CallStage.RINGING, CallStage.CONNECTED -> {
            val infiniteTransition = rememberInfiniteTransition(label = "call_pulse")
            val pulse by infiniteTransition.animateFloat(
                initialValue = 0f,
                targetValue = 1f,
                animationSpec = infiniteRepeatable(
                    animation = tween(1800, easing = FastOutSlowInEasing),
                    repeatMode = RepeatMode.Restart
                ),
                label = "call_ring_pulse"
            )
            val gold = MaterialTheme.colorScheme.primary
            val emerald = MaterialTheme.colorScheme.secondary

            Box(
                modifier = modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFF070A10),
                                MaterialTheme.colorScheme.surface,
                                Color(0xFF070A10)
                            )
                        )
                    )
                    .padding(28.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .widthIn(max = 520.dp)
                        .align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.padding(top = 24.dp)
                    ) {
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(999.dp)
                        ) {
                            Text(
                                text = if (stage == CallStage.RINGING) "INCOMING SIMULATED CALL" else formatCallTimer(callSeconds),
                                style = MaterialTheme.typography.labelMedium,
                                color = gold,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = customCallerName.ifBlank { "VIP Caller" },
                            style = MaterialTheme.typography.displaySmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = customSubtitle.ifBlank { "Private Line" },
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Box(
                        modifier = Modifier.size(220.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            if (stage == CallStage.RINGING) {
                                listOf(pulse, (pulse + 0.45f) % 1f).forEach { p ->
                                    drawCircle(
                                        color = gold.copy(alpha = (1f - p) * 0.55f),
                                        radius = (size.minDimension / 2f) * (0.45f + 0.52f * p),
                                        style = Stroke(width = 3f)
                                    )
                                }
                            } else {
                                drawCircle(
                                    color = emerald.copy(alpha = 0.4f),
                                    radius = size.minDimension * 0.42f,
                                    style = Stroke(width = 3f)
                                )
                            }
                        }

                        Image(
                            painter = painterResource(id = R.drawable.img_caller_avatar),
                            contentDescription = stringResource(id = R.string.cd_caller_avatar),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(144.dp)
                                .clip(CircleShape)
                        )
                    }

                    if (stage == CallStage.RINGING) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 24.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            CallCircleAction(
                                icon = Icons.Rounded.CallEnd,
                                label = "Decline",
                                containerColor = MaterialTheme.colorScheme.error,
                                onClick = {
                                    onLogCompleted(
                                        PrankMode.FAKE_CALL,
                                        customCallerName.ifBlank { "VIP Caller" },
                                        "Declined incoming call prank",
                                        0
                                    )
                                    stage = CallStage.CONFIG
                                },
                                modifier = Modifier.testTag("decline_fake_call")
                            )
                            CallCircleAction(
                                icon = Icons.Rounded.Call,
                                label = "Answer",
                                containerColor = MaterialTheme.colorScheme.secondary,
                                onClick = { stage = CallStage.CONNECTED },
                                modifier = Modifier.testTag("answer_fake_call")
                            )
                        }
                    } else {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(24.dp),
                            modifier = Modifier.padding(bottom = 24.dp)
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(28.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                CallCircleAction(
                                    icon = Icons.Rounded.MicOff,
                                    label = if (muted) "Muted" else "Mute",
                                    containerColor = if (muted) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                                    onClick = { muted = !muted }
                                )
                                CallCircleAction(
                                    icon = Icons.AutoMirrored.Rounded.VolumeUp,
                                    label = if (speakerOn) "Speaker ON" else "Speaker",
                                    containerColor = if (speakerOn) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                                    onClick = { speakerOn = !speakerOn }
                                )
                            }

                            CallCircleAction(
                                icon = Icons.Rounded.CallEnd,
                                label = "End Prank Call",
                                containerColor = MaterialTheme.colorScheme.error,
                                onClick = {
                                    onLogCompleted(
                                        PrankMode.FAKE_CALL,
                                        customCallerName.ifBlank { "VIP Caller" },
                                        "Simulated call answered",
                                        callSeconds
                                    )
                                    stage = CallStage.CONFIG
                                },
                                modifier = Modifier.testTag("end_fake_call")
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CallCircleAction(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    containerColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier
    ) {
        Surface(
            modifier = Modifier
                .size(68.dp)
                .clip(CircleShape)
                .clickable(onClick = onClick),
            shape = CircleShape,
            color = containerColor
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = Color.White,
                    modifier = Modifier.size(30.dp)
                )
            }
        }
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

private fun formatCallTimer(seconds: Int): String {
    val mins = seconds / 60
    val secs = seconds % 60
    return "%02d:%02d  ·  PRANK ACTIVE".format(mins, secs)
}
