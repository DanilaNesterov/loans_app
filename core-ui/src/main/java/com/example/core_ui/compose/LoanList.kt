package com.example.core_ui.compose

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.core_loans.presentation.LoanUiModel
import com.example.core_ui.R
import com.example.core_ui.theme.AppTheme
import com.example.core_ui.theme.NesterovHomeworkTheme

@Composable
fun LoanList(
    loans: List<LoanUiModel>,
    onLoanClick: (LoanUiModel) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier) {
        items(items = loans, key = { loan -> loan.id }) { loan ->
            LoanItem(
                loan = loan,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onLoanClick(loan) }
            )
        }
    }
}

@Composable
private fun LoanItem(
    loan: LoanUiModel,
    modifier: Modifier = Modifier
) {
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = modifier.padding(vertical = 8.dp, horizontal = 16.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = stringResource(R.string.loan_list_item_id, loan.id),
                style = MaterialTheme.typography.bodyLarge,
                color = AppTheme.colors.fontPrimary
            )

            Text(
                text = loan.state,
                style = MaterialTheme.typography.labelSmall,
                color = AppTheme.colors.fontSecondary
            )
        }
        Column(
            horizontalAlignment = Alignment.End
        ) {
            Text(
                text = stringResource(R.string.laon_list_item_amount, loan.amount),
                style = MaterialTheme.typography.bodyLarge,
                color = AppTheme.colors.fontPrimary
            )

            Text(
                text = loan.shortDate,
                style = MaterialTheme.typography.labelSmall,
                color = AppTheme.colors.fontSecondary
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LoanItemPreview() {
    NesterovHomeworkTheme {
        LoanItem(
            loan = LoanUiModel(
                id = 176899134565,
                firstName = "Данила",
                lastName = "Нестеров",
                phoneNumber = "7 983 306-00-06",
                amount = "10 000",
                percent = "12 %",
                period = "5",
                shortDate = "25.05.2024",
                fullDate = "25, сентября, вс",
                state = "Одобрен",
            ),
        )
    }
}