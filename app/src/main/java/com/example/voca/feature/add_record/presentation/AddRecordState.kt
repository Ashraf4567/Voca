package com.example.voca.feature.add_record.presentation

import com.example.voca.feature.add_record.presentation.model.Mood

data class AddRecordState(
    val title: String = "",
    val selectedMood: Mood? = null,
    val tags: List<String> = emptyList(),
    val audioFilePath: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val isPlaying: Boolean = false
)
