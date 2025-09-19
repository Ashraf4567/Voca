package com.example.voca.feature.home.data.repo

import android.content.Context
import android.util.Log
import com.example.voca.feature.home.data.VoiceNoteDao
import com.example.voca.feature.home.data.model.VoiceNote
import com.example.voca.feature.home.data.toVoiceNote
import com.example.voca.feature.home.data.toVoiceNoteDao
import com.example.voca.util.SyncStatus
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.storage.UploadStatus
import io.github.jan.supabase.storage.storage
import io.github.jan.supabase.storage.uploadAsFlow
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileNotFoundException

class VoiceNotesRepositoryImpl(
    private val dao: VoiceNoteDao,
    private val supabaseClient: SupabaseClient,
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO,
    context: Context
) : VoiceNotesRepository {

    private val voiceDir = File(context.filesDir, "voice")
    private val bucket = "voice-notes"

    init {
        if (!voiceDir.exists()) {
            voiceDir.mkdir()
        }
    }

    override fun getVoiceFile(): File {
        return File(voiceDir, "${System.currentTimeMillis()}.mp3")
    }

    override fun getAllVoiceNotes(): Flow<List<VoiceNote>> = flow {
        dao.getAllVoiceNotes().map { list ->
            list.map { it.toVoiceNote() }
        }
    }

    override suspend fun getVoiceNoteById(id: Int): VoiceNote? {
        return dao.getVoiceNoteById(id)?.toVoiceNote()
    }

    override fun insertVoiceNote(voiceNote: VoiceNote) = flow<VoiceNoteResult> {
        //dao.insertVoiceNote(voiceNote.toVoiceNoteDao())
        try {
            withContext(ioDispatcher) {

                val userId = voiceNote.userId

                val fileName = "${voiceNote.id}.mp3"
                val remotePath = "$userId/$fileName"

                val file = File(voiceNote.audioFilePath)
                if (!file.exists()) {
                    throw FileNotFoundException("File not found: ${file.absolutePath}")
                }
                supabaseClient.storage
                    .from(bucket)
                    .uploadAsFlow(
                        remotePath,
                        file.readBytes()
                    ){
                        upsert = false
                    }.collect{
                        when(it){
                            is UploadStatus.Progress -> {
                                emit(VoiceNoteResult.InProgress(it.totalBytesSend.toFloat() / it.contentLength * 100))
                            }
                            is UploadStatus.Success -> {
                                val remoteUrl = supabaseClient
                                    .storage
                                    .from(bucket)
                                    .authenticatedUrl(path = remotePath)
                                dao
                                    .insertVoiceNote(
                                        voiceNote.copy(
                                            remoteFilePath = remoteUrl,
                                            syncStatus = SyncStatus.SYNCED
                                        ).toVoiceNoteDao()
                                    )
                                emit(VoiceNoteResult.Success(remoteUrl))
                            }
                        }
                    }


            }
        } catch (e: Exception) {
            emit(VoiceNoteResult.Error(e))
            e.printStackTrace()
        }
    }
}

sealed class VoiceNoteResult{
    data class InProgress(val progress: Float): VoiceNoteResult()
    data class Success(val response: String): VoiceNoteResult()
    data class Error(val exception: Exception): VoiceNoteResult()
}