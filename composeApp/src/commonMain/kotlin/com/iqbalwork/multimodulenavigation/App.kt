package com.iqbalwork.multimodulenavigation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.iqbalwork.multimodulenavigation.navigation.Screen
import com.iqbalwork.payment.PaymentScreen
import com.iqbalwork.reservation.ReservationScreen
import org.jetbrains.compose.resources.painterResource

import multimodulenavigation.composeapp.generated.resources.Res
import multimodulenavigation.composeapp.generated.resources.compose_multiplatform

@Composable
@Preview
fun App() {
    MaterialTheme {

        val rootNavController = rememberNavController()

        NavHost(
            navController = rootNavController,
            startDestination = Screen.ReservationRoute
        ) {

            composable<Screen.ReservationRoute> { backStackEntry ->
                ReservationScreen {
                    rootNavController.navigate(
                        Screen.PaymentRoute(
                            orderId = "1110000Baso",
                            amount = 20000.0
                        )
                    )
                }
            }

            composable<Screen.PaymentRoute> { backStackEntry ->
                val args = backStackEntry.toRoute<Screen.PaymentRoute>()
                val orderId = args.orderId
                val amount = args.amount
                PaymentScreen(
                    orderId = orderId,
                    amount = amount
                )
            }

        }

//        var showContent by remember { mutableStateOf(false) }
//        Column(
//            modifier = Modifier
//                .background(MaterialTheme.colorScheme.primaryContainer)
//                .safeContentPadding()
//                .fillMaxSize(),
//            horizontalAlignment = Alignment.CenterHorizontally,
//        ) {
//            Button(onClick = { showContent = !showContent }) {
//                Text("Click me!")
//            }
//            AnimatedVisibility(showContent) {
//                val greeting = remember { Greeting().greet() }
//                Column(
//                    modifier = Modifier.fillMaxWidth(),
//                    horizontalAlignment = Alignment.CenterHorizontally,
//                ) {
//                    Image(painterResource(Res.drawable.compose_multiplatform), null)
//                    Text("Compose: $greeting")
//                }
//            }
//        }
    }
}
