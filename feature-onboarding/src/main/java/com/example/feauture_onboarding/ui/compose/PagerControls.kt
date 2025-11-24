package com.example.feauture_onboarding.ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.core_ui.theme.AppTheme
import com.example.core_ui.theme.NesterovHomeworkTheme
import com.example.feauture_onboarding.R

@Composable
fun PageControls(
    currentPage: Int,
    totalPages: Int,
    onNextClick: () -> Unit,
    onBackClick: () -> Unit,
    onCompleteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .fillMaxWidth()
            .height(60.dp)
            .background(color = AppTheme.colors.backgroundPrimary)
            .border(width = 1.dp, color = AppTheme.colors.borderPrimary)
    ) {
        if (currentPage > 0) {
            PagerButton(
                text = stringResource(R.string.pager_button_button_back_text),
                onClick = onBackClick,
                modifier = Modifier.weight(1f)
            )

        } else {
            Spacer(
                modifier = Modifier
                    .weight(1f)
                    .size(48.dp)
            )
        }

        PageIndicator(
            currentPage = currentPage,
            totalPages = totalPages
        )

        PagerButton(
            text = if (currentPage != totalPages - 1) {
                stringResource(R.string.pager_button_button_next_text)
            } else {
                stringResource(R.string.pager_button_button_close_text)
            },
            onClick = if (currentPage < totalPages - 1) {
                onNextClick
            } else {
                onCompleteClick
            },
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun PagerButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            )
    ) {
        Text(
            text = text,
            color = AppTheme.colors.fontPrimary,
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Right
        )
    }
}

@Composable
private fun PageIndicator(
    currentPage: Int,
    totalPages: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        repeat(totalPages) { page ->
            val color = if (page == currentPage) {
                AppTheme.colors.iconSecondary
            } else {
                AppTheme.colors.iconDisable
            }

            val size = if (page == currentPage) {
                12.dp
            } else {
                8.dp
            }

            Box(
                modifier = Modifier
                    .padding(4.dp)
                    .clip(CircleShape)
                    .background(color)
                    .size(size)
            )
        }
    }
}

@Composable
@Preview(showBackground = true)
private fun PageControlsPreview() {
    NesterovHomeworkTheme {
        PageControls(
            currentPage = 1,
            totalPages = 3,
            onNextClick = { },
            onBackClick = { },
            onCompleteClick = { },
        )
    }
}