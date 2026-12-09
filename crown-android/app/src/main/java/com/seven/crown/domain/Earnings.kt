package com.seven.crown.domain

data class EarningsInput(
    val players: Int,
    val averageDeposit: Double,
    val commissionPercent: Double,
)

/** Estimated earnings = players x average deposit x commission rate. */
fun estimateEarnings(input: EarningsInput): Double {
    val players = input.players.coerceAtLeast(0)
    val averageDeposit = input.averageDeposit.coerceAtLeast(0.0)
    val commissionPercent = input.commissionPercent.coerceAtLeast(0.0)
    return players * averageDeposit * commissionPercent / 100.0
}
