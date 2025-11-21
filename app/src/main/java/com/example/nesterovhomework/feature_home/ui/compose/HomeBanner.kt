package com.example.nesterovhomework.feature_home.ui.compose

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.nesterovhomework.core_ui.theme.AppTheme
import com.example.nesterovhomework.core_ui.theme.NesterovHomeworkTheme

@Composable
fun HomeBanner(
    modifier: Modifier = Modifier
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = AppTheme.colors.primary
        ),
        shape = MaterialTheme.shapes.large,
        modifier = modifier
    ) {
        Column(modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 28.dp)
        ) {
            Text(
                text = "Получите займ\nв 2 клика",
                style = MaterialTheme.typography.headlineMedium,
                color = AppTheme.colors.fontPrimary
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Деньги наличными\nна любые цели",
                style = MaterialTheme.typography.bodyMedium,
                color = AppTheme.colors.fontPrimary
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeBannerPreview() {
    NesterovHomeworkTheme {
        HomeBanner()
    }
}