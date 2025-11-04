package com.example.voca.feature.add_record.presentation

import AddRecordViewModel
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.VectorConverter
import androidx.compose.animation.core.animateValue
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowLeft
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.voca.feature.add_record.presentation.model.Mood
import org.koin.androidx.compose.koinViewModel

@Composable
fun AddRecordScreen(modifier: Modifier = Modifier) {

    val viewModel = koinViewModel<AddRecordViewModel>()
    val state by viewModel.state.collectAsStateWithLifecycle(AddRecordState())

    AddRecordContent(
        modifier = modifier,
        state = state,
        onTitleChange = viewModel::onTitleChange,
        onSelectedMoodChange = viewModel::onSelectedMoodChange
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddRecordContent(
    modifier: Modifier,
    state: AddRecordState,
    onTitleChange: (String) -> Unit,
    onSelectedMoodChange: (Mood) -> Unit
) {

    val sheetState = rememberModalBottomSheetState()
    var showBottomSheet by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {Text(text = "New Entry" , fontWeight = FontWeight.Bold)},
                navigationIcon = {
                    IconButton(
                        onClick = { /*TODO*/ }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.KeyboardArrowLeft,
                            contentDescription = null
                        )
                    }
                }
            )
        },

    ) {paddingValues ->
        Column(
            modifier = modifier
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
                .fillMaxSize()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Color.Blue.copy(alpha = .1f))
                        .size(38.dp),
                    onClick = { /*TODO*/ }
                ) {
                    Icon(
                        modifier = Modifier,
                        imageVector = Icons.Outlined.Add,
                        tint = Color.Gray,
                        contentDescription = null
                    )
                }

                Spacer(modifier = Modifier.width(15.dp))

                OutlinedTextField(
                    modifier = Modifier.weight(1f),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color.Transparent,
                        unfocusedBorderColor = Color.Transparent
                    ),
                    value = state.title,
                    textStyle = TextStyle(
                        fontWeight = FontWeight.Medium,
                        fontSize = 30.sp
                    ),
                    onValueChange = onTitleChange,
                    placeholder = {
                        Text(
                            text = "Add title",
                            color = Color.Gray.copy(alpha = .5f),
                            fontWeight = FontWeight.Medium,
                            fontSize = 30.sp
                        )
                    }
                )

                Spacer(modifier = Modifier.width(15.dp))

            }
            AudioWaveform()
        }
    }
}

@Composable
fun AudioWaveform() {
    val infiniteAnimation = rememberInfiniteTransition(label = "")
    val animBarHeight by infiniteAnimation.animateValue(
        initialValue = 0.dp,
        targetValue = 100.dp,
        typeConverter = Dp.VectorConverter,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 900,
                easing = LinearEasing,
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = ""
    )

    val ampls = listOf(20, 50, 80, 30, 60, 100,20, 50, 80, 30, 60, 100,20, 50, 80, 30, 60, 100,20, 50, 80, 30, 60, 100)

    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
    ) {

        val barWidth = 6.dp.toPx()
        val barSpacing = 4.dp.toPx()

        ampls.forEachIndexed{index , ampl ->
            val x = index * (barWidth + barSpacing)
            val barHeight = (ampl / 100f) * size.height

            drawRoundRect(
                color = Color.Gray,
                topLeft = Offset(x, size.height - barHeight),
                size = Size(barWidth, barHeight),
                cornerRadius = CornerRadius(20.dp.toPx())
            )
        }

    }
}

@Preview(showBackground = true)
@Composable
private fun AddRecPrev() {
    AddRecordContent(Modifier , AddRecordState(), {}, {})
}