package com.example.voca.feature.add_record.presentation.components

import android.content.res.Configuration
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.voca.feature.add_record.presentation.model.Mood
import com.example.voca.ui.theme.VocaTheme

@Composable
fun MoodSelectorContent(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "How are you doing?",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(16.dp))

        MoodIconList()

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = { /*TODO*/ },
                modifier = Modifier.weight(.3f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = Color(0xFF357AF5)
                )
            ) {
                Text(
                    text = "Cancel",
                    fontSize = 16.sp
                )
            }

            Button(
                onClick = { /*TODO*/ },
                modifier = Modifier.weight(.5f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF357AF5),
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "Confirm",
                    fontSize = 16.sp
                )
            }
        }
    }
}

@Composable
fun MoodIconList(modifier: Modifier = Modifier) {

    var selectedMood by remember { mutableStateOf(Mood.HAPPY) }

    LazyRow(
        modifier = modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        contentPadding = PaddingValues(horizontal = 16.dp)
    ) {
        Mood.entries.forEach { mood ->
            item {
                MoodIcon(
                    modifier = modifier,
                    mood = mood,
                    isSelected = mood == selectedMood,
                    onClick = {
                        selectedMood = mood
                    }
                )
            }

        }
    }
}

@Composable
fun MoodIcon(
    modifier: Modifier = Modifier,
    mood: Mood,
    isSelected: Boolean = false,
    onClick: () -> Unit = {}
) {
    val animatedSize = animateDpAsState(
        targetValue = if (isSelected) 60.dp else 40.dp,
        label = ""
    )
    val animatedFontSize = animateIntAsState(
        targetValue = if (isSelected) 16 else 12,
        label = ""
    )
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            modifier = modifier
                .clickable { onClick() }
                .size(animatedSize.value)
                .graphicsLayer(
                    alpha = if (isSelected) 1f else 0.5f
                ),
            painter = painterResource(id = mood.icon),
            contentDescription = mood.title,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = mood.title,
            fontSize = animatedFontSize.value.sp
        )
    }
}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_NO)
@Composable
private fun MoodSelectorPrev() {

    MoodSelectorContent()


}