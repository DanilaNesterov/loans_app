package com.example.nesterovhomework.feature_onboarding.ui.compose

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.nesterovhomework.core_ui.theme.AppTheme

@Composable
fun OnboardingPagerContent(
    @StringRes titleRes: Int,
    @StringRes textRes: Int,
    @DrawableRes imageRes: Int,
    modifier: Modifier = Modifier
) {
    Column(
        verticalArrangement = Arrangement.Top,
        modifier = modifier
    ) {
        OnboardingImage(
            imageRes = imageRes,
            modifier = Modifier.fillMaxWidth()
        )

        OnboardingTitleAndText(
            titleRes = titleRes,
            textRes = textRes,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun OnboardingTitleAndText(
    @StringRes titleRes: Int,
    @StringRes textRes: Int,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        Text(
            text = stringResource(titleRes),
            style = MaterialTheme.typography.headlineLarge,
            textAlign = TextAlign.Start,
            color = AppTheme.colors.fontPrimary,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = stringResource(textRes),
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Start,
            color = AppTheme.colors.fontPrimary,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun OnboardingImage(
    @DrawableRes imageRes: Int,
    modifier: Modifier = Modifier
) {
    Image(
        painter = painterResource(imageRes),
        contentDescription = null,
        modifier = modifier
    )
}
