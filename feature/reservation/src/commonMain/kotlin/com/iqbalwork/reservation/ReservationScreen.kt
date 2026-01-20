package com.iqbalwork.reservation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/**
 * iqbalfauzi
 * Email: work.iqbalfauzi@gmail.com
 * Github: https://github.com/iqbalwork
 */
@Composable
fun ReservationScreen(onContinuePayment: () -> Unit) {
    ReservationContent { onContinuePayment() }
}

@Composable
fun ReservationContent(onContinuePayment: () -> Unit) {
    Scaffold { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Reservation Screen")
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = onContinuePayment,
                content = {
                    Text(text = "Continue to payment")
                }
            )
        }
    }
}

@Preview
@Composable
fun PreviewReservationCntent() {
    ReservationContent {

    }
}
