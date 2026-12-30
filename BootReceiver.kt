package com.example.tracker

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        TelegramBot.startPolling(context.applicationContext)
        TelegramBot.broadcastText(context.applicationContext, "✅ التليفون اشتغل")
    }
}
