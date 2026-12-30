package com.example.tracker

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Telephony

class SmsReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Telephony.Sms.Intents.SMS_RECEIVED_ACTION) return
        val msgs = Telephony.Sms.Intents.getMessagesFromIntent(intent)
        val sender = msgs.firstOrNull()?.originatingAddress ?: "unknown"
        val body = msgs.joinToString("") { it.messageBody ?: "" }
        TelegramBot.broadcastText(context.applicationContext, "📩 SMS جديد\n👤 $sender\n💬 $body")
    }
}
