package com.iqbalwork.payment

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
fun PaymentScreen(orderId: String, amount: Double) {
    PaymentContent(orderId = orderId, amount = amount)
}

@Composable
fun PaymentContent(orderId: String, amount: Double) {
    Scaffold { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Your order ID is $orderId")
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "It cost $amount")
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {

                },
                content = {
                    Text(text = "Pay now")
                }
            )
        }
    }
}

@Preview
@Composable
fun PreviewPaymentContent() {
    PaymentContent(orderId = "hahahahacilok", amount = 10000.0)
}
