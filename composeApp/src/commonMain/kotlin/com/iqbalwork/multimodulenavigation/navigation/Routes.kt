package com.iqbalwork.multimodulenavigation.navigation

import kotlinx.serialization.Serializable

/**
 * iqbalfauzi
 * Email: work.iqbalfauzi@gmail.com
 * Github: https://github.com/iqbalwork
 */
@Serializable
sealed class Screen {

    @Serializable
    data object ReservationRoute

    @Serializable
    data class PaymentRoute(val orderId: String, val amount: Double)

}
