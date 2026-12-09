package com.seven.crown.data

data class FaqItem(
    val question: String,
    val answer: String,
)

val FaqItems: List<FaqItem> = listOf(
    FaqItem(
        question = "How do I get my referral link?",
        answer = "Open the Referrals tab. Your code ${CrownLinks.REFERRAL_CODE} and your link are ready to copy or share.",
    ),
    FaqItem(
        question = "How do I register as a VIP player?",
        answer = "Tap VIP Registration on the Updates tab. It opens the registration page with your referral code already included.",
    ),
    FaqItem(
        question = "How do I contact the agent bot?",
        answer = "Tap Telegram Bot on the Updates tab to open @crownagent_app in Telegram.",
    ),
    FaqItem(
        question = "Where do I see the latest announcements?",
        answer = "The Updates tab lists recent channel posts. Tap refresh to load new ones, or open Channel for the full Telegram feed.",
    ),
    FaqItem(
        question = "How does the daily check-in work?",
        answer = "Check in once per day to build a streak. If you miss a day, the streak restarts at 1 on your next check-in.",
    ),
)
