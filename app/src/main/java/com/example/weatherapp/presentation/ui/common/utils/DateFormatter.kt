package com.example.weatherapp.presentation.ui.common.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

object DateFormatter {

    private fun timeFormat() = SimpleDateFormat("HH:mm", Locale.getDefault())
    private fun dateFormat() = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    private fun shortWeekdayFormat() = SimpleDateFormat("EEE", Locale.getDefault())

    fun formatTime(timestamp: Long): String = timeFormat().format(Date(timestamp))

    fun formatDate(timestamp: Long): String = dateFormat().format(Date(timestamp))

    fun formatShortWeekday(timestamp: Long): String = shortWeekdayFormat().format(Date(timestamp))

    fun formatUpdateTime(timestamp: Long): String {
        val now = System.currentTimeMillis()
        val diff = now - timestamp
        val isChinese = Locale.getDefault().language.startsWith("zh")
        return when {
            diff < TimeUnit.MINUTES.toMillis(1) -> {
                if (isChinese) "刚刚更新" else "Updated just now"
            }

            diff < TimeUnit.HOURS.toMillis(1) -> {
                val minutes = TimeUnit.MILLISECONDS.toMinutes(diff)
                if (isChinese) "${minutes} 分钟前" else "$minutes min ago"
            }

            diff < TimeUnit.DAYS.toMillis(1) -> {
                val hours = TimeUnit.MILLISECONDS.toHours(diff)
                if (isChinese) "${hours} 小时前" else "$hours hr ago"
            }

            else -> {
                val days = TimeUnit.MILLISECONDS.toDays(diff)
                if (isChinese) "${days} 天前" else "$days days ago"
            }
        }
    }

    fun formatHourlyTime(timeString: String): String {
        return try {
            val timePart = timeString.split("T").getOrNull(1)?.split("+")?.getOrNull(0) ?: timeString
            if (timePart.contains(":")) {
                val hour = timePart.split(":").firstOrNull()?.toIntOrNull()
                hour?.let { String.format(Locale.getDefault(), "%02d:00", it) } ?: timePart
            } else {
                timePart
            }
        } catch (_: Exception) {
            timeString
        }
    }

    fun formatDailyDate(dateString: String): String {
        return try {
            val parts = dateString.split("-")
            if (parts.size >= 3) {
                val month = parts[1].toIntOrNull()
                val day = parts[2].toIntOrNull()
                if (month != null && day != null) "$month/$day" else dateString
            } else {
                dateString
            }
        } catch (_: Exception) {
            dateString
        }
    }

    fun getDayOfWeek(dateString: String): String {
        return try {
            val date = dateFormat().parse(dateString) ?: return ""
            formatShortWeekday(date.time)
        } catch (_: Exception) {
            ""
        }
    }
}
