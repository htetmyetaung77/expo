package com.seven.crown.domain

import java.time.LocalDate

data class CheckInState(
    val streak: Int = 0,
    val lastCheckIn: LocalDate? = null,
)

fun CheckInState.isCheckedIn(today: LocalDate): Boolean = lastCheckIn == today

/** A streak only counts while the last check-in was today or yesterday. */
fun CheckInState.displayStreak(today: LocalDate): Int {
    val last = lastCheckIn ?: return 0
    val isCurrent = last == today || last == today.minusDays(1)
    return if (isCurrent) streak else 0
}

fun CheckInState.recordCheckIn(today: LocalDate): CheckInState {
    if (isCheckedIn(today)) return this
    val continuesStreak = lastCheckIn == today.minusDays(1)
    return CheckInState(
        streak = if (continuesStreak) streak + 1 else 1,
        lastCheckIn = today,
    )
}
