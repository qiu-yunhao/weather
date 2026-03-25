package com.example.weatherapp.presentation.ui.common.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

object DateFormatter {
    
    private val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    private val weekdayFormat = SimpleDateFormat("EEEE", Locale.getDefault())
    private val shortWeekdayFormat = SimpleDateFormat("EEE", Locale.getDefault())
    private val fullDateTimeFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
    private val monthDayFormat = SimpleDateFormat("MM/dd", Locale.getDefault())
    
    fun formatTime(timestamp: Long): String {
        return timeFormat.format(Date(timestamp))
    }
    
    fun formatDate(timestamp: Long): String {
        return dateFormat.format(Date(timestamp))
    }
    
    fun formatWeekday(timestamp: Long): String {
        return weekdayFormat.format(Date(timestamp))
    }
    
    fun formatShortWeekday(timestamp: Long): String {
        return shortWeekdayFormat.format(Date(timestamp))
    }
    
    fun formatFullDateTime(timestamp: Long): String {
        return fullDateTimeFormat.format(Date(timestamp))
    }
    
    fun formatMonthDay(timestamp: Long): String {
        return monthDayFormat.format(Date(timestamp))
    }
    
    fun formatSunTime(sunrise: Long, sunset: Long): String {
        val sunriseStr = formatTime(sunrise)
        val sunsetStr = formatTime(sunset)
        return "日出 $sunriseStr / 日落 $sunsetStr"
    }
    
    fun formatUpdateTime(timestamp: Long): String {
        val now = System.currentTimeMillis()
        val diff = now - timestamp
        
        return when {
            diff < TimeUnit.MINUTES.toMillis(1) -> "刚刚更新"
            diff < TimeUnit.HOURS.toMillis(1) -> {
                val minutes = TimeUnit.MILLISECONDS.toMinutes(diff)
                "${minutes}分钟前更新"
            }
            diff < TimeUnit.DAYS.toMillis(1) -> {
                val hours = TimeUnit.MILLISECONDS.toHours(diff)
                "${hours}小时前更新"
            }
            else -> {
                val days = TimeUnit.MILLISECONDS.toDays(diff)
                "${days}天前更新"
            }
        }
    }
    
    fun formatHourlyTime(timeString: String): String {
        return try {
            // 假设时间字符串格式为 "2025-03-25T14:00+08:00" 或类似
            val timePart = timeString.split("T").getOrNull(1)?.split("+")?.getOrNull(0) ?: timeString
            if (timePart.contains(":")) {
                val hour = timePart.split(":").firstOrNull()?.toIntOrNull()
                hour?.let {
                    when {
                        it == 0 -> "00:00"
                        it < 10 -> "0$it:00"
                        else -> "$it:00"
                    }
                } ?: timePart
            } else {
                timePart
            }
        } catch (e: Exception) {
            timeString
        }
    }
    
    fun formatDailyDate(dateString: String): String {
        return try {
            // 假设日期字符串格式为 "2025-03-25"
            val parts = dateString.split("-")
            if (parts.size >= 3) {
                val month = parts[1].toIntOrNull()
                val day = parts[2].toIntOrNull()
                if (month != null && day != null) {
                    "${month}月 ${day}日"
                } else {
                    dateString
                }
            } else {
                dateString
            }
        } catch (e: Exception) {
            dateString
        }
    }
    
    fun isToday(dateString: String): Boolean {
        return try {
            val inputDate = dateFormat.parse(dateString)
            val today = Date()
            dateFormat.format(inputDate) == dateFormat.format(today)
        } catch (e: Exception) {
            false
        }
    }
    
    fun getDayOfWeek(dateString: String): String {
        return try {
            val date = dateFormat.parse(dateString)
            formatShortWeekday(date.time)
        } catch (e: Exception) {
            ""
        }
    }
}