import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.voca.core.media.player.AudioPlayer
import com.example.voca.core.presentation.navigation.AddRecordScreen
import com.example.voca.feature.add_record.presentation.AddRecordState
import com.example.voca.feature.add_record.presentation.model.Mood
import com.example.voca.feature.home.data.repo.VoiceNotesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import java.io.File
import kotlin.random.Random

class AddRecordViewModel(
    savedStateHandle: SavedStateHandle,
    private val voiceNotesRepository: VoiceNotesRepository,
    private val audioPlayer: AudioPlayer
) : ViewModel() {

    private val recordFilePath = savedStateHandle.toRoute<AddRecordScreen>().recordPath

    private val _state = MutableStateFlow(AddRecordState())
    val state = _state.asStateFlow()
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            AddRecordState()
        )

    fun onTitleChange(title: String) {
        _state.update {
            it.copy(
                title = title
            )
        }
    }
    fun onSelectedMoodChange(mood: Mood) {
        _state.update {
            it.copy(
                selectedMood = mood
            )
        }
    }


}