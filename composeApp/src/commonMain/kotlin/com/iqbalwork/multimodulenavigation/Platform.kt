package com.iqbalwork.multimodulenavigation

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform