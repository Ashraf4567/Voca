package com.example.voca.core.data

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.voca.core.data.model.VoiceNoteEntity
import com.example.voca.feature.home.data.Converters
import com.example.voca.feature.home.data.VoiceNoteDao

@Database(
    entities = [
        VoiceNoteEntity::class
    ], version = 1, exportSchema = true
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun voiceNotesDao(): VoiceNoteDao
}