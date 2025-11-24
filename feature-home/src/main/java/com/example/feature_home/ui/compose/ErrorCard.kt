package com.example.feature_home.ui.compose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.core_ui.compose.AppButton
import com.example.core_ui.theme.AppTheme
import com.example.feature_home.R

@Composable
fun ErrorCard(
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = AppTheme.colors.backgroundPrimary
        ),
        shape = MaterialTheme.shapes.large,
        modifier = modifier
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = stringResource(R.string.loan_amount_card_error_text),
                style = MaterialTheme.typography.bodyLarge,
                color = AppTheme.colors.fontPrimary
            )

            Spacer(modifier = Modifier.height(8.dp))

            AppButton(
                text = stringResource(R.string.loan_amount_card_error_retry),
                onClick = onRetryClick
            )
        }
    }
}