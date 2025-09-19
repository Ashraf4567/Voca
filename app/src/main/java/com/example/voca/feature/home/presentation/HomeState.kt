package com.example.voca.feature.home.presentation

import com.example.voca.feature.home.data.model.VoiceNote

data class HomeState(
    val isRecording: Boolean = false,
    val voiceNotes: List<VoiceNote> = emptyList(),
    val listError: String? = null,
    val isLoading: Boolean = false,
    val selectedVoiceNote: VoiceNote? = null,
)
