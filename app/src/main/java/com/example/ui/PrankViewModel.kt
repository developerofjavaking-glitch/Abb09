package com.example.ui

import android.app.Application
import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.PrankLogEntry
import com.example.data.PrankMode
import com.example.data.PrankRepository
import com.example.network.NetworkConnectivityMonitor
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.UUID

class PrankViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = PrankRepository(application)
    private val networkMonitor = NetworkConnectivityMonitor(application)

    val isOnline: StateFlow<Boolean> = networkMonitor.isConnected

    private val _forceOfflinePreview = MutableStateFlow(false)
    val forceOfflinePreview: StateFlow<Boolean> = _forceOfflinePreview.asStateFlow()

    private val _offlineDismissed = MutableStateFlow(false)

    val showOfflineOverlay: StateFlow<Boolean> = combine(
        isOnline,
        _forceOfflinePreview,
        _offlineDismissed
    ) { online, preview, dismissed ->
        preview || (!online && !dismissed)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    val logs: StateFlow<List<PrankLogEntry>> = repository.logsFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val hapticsEnabled: StateFlow<Boolean> = repository.hapticsEnabledFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)

    val soundEnabled: StateFlow<Boolean> = repository.soundEnabledFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)

    fun toggleOfflinePreview() {
        _forceOfflinePreview.value = !_forceOfflinePreview.value
        triggerTickHaptic()
    }

    fun dismissOfflineOverlay() {
        _forceOfflinePreview.value = false
        _offlineDismissed.value = true
        triggerTickHaptic()
    }

    fun retryConnection() {
        triggerTickHaptic()
        val connected = networkMonitor.refresh()
        if (connected) {
            _forceOfflinePreview.value = false
            _offlineDismissed.value = false
        }
    }

    fun setHapticsEnabled(enabled: Boolean) {
        viewModelScope.launch { repository.setHapticsEnabled(enabled) }
    }

    fun setSoundEnabled(enabled: Boolean) {
        viewModelScope.launch { repository.setSoundEnabled(enabled) }
    }

    fun logPrank(mode: PrankMode, title: String, subtitle: String, durationSeconds: Int) {
        viewModelScope.launch {
            repository.addLog(
                PrankLogEntry(
                    id = UUID.randomUUID().toString(),
                    mode = mode,
                    title = title,
                    subtitle = subtitle,
                    timestampMillis = System.currentTimeMillis(),
                    durationSeconds = durationSeconds
                )
            )
        }
    }

    fun clearHistory() {
        viewModelScope.launch { repository.clearLogs() }
    }

    fun triggerTickHaptic() {
        if (!hapticsEnabled.value) return
        vibrateOnce(35L)
    }

    fun triggerPulseVibration() {
        if (!hapticsEnabled.value) return
        vibrateOnce(220L)
    }

    fun playClassicTone(toneType: Int = ToneGenerator.TONE_PROP_BEEP, durationMs: Int = 180) {
        if (!soundEnabled.value) return
        runCatching {
            val tg = ToneGenerator(AudioManager.STREAM_MUSIC, 70)
            tg.startTone(toneType, durationMs)
            viewModelScope.launch {
                kotlinx.coroutines.delay(durationMs.toLong() + 100L)
                runCatching { tg.release() }
            }
        }
    }

    private fun vibrateOnce(durationMs: Long) {
        runCatching {
            val ctx = getApplication<Application>()
            val vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val vm = ctx.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
                vm.defaultVibrator
            } else {
                @Suppress("DEPRECATION")
                ctx.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
            }
            if (!vibrator.hasVibrator()) return
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator.vibrate(VibrationEffect.createOneShot(durationMs, VibrationEffect.DEFAULT_AMPLITUDE))
            } else {
                @Suppress("DEPRECATION")
                vibrator.vibrate(durationMs)
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        networkMonitor.unregister()
    }
}
