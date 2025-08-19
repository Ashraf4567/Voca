package com.example.voca.feature.home.data

import androidx.room.TypeConverter
import com.example.voca.util.SyncStatus

// TODO: add to the table
class Converters {
    @TypeConverter
    fun fromSyncStatus(status: SyncStatus): String = status.name

    @TypeConverter
    fun toSyncStatus(status: String): SyncStatus = SyncStatus.valueOf(status)
}