package com.test.partnerkinapp.presentation.util

import android.content.Context
import com.test.partnerkinapp.R
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

object DateUtils {
    
    fun formatDate(context: Context, dateString: String): Pair<String, String> {
        return try {
            val format = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val date = format.parse(dateString)
            val calendar = Calendar.getInstance()
            calendar.time = date ?: return Pair("", "")
            
            val day = calendar.get(Calendar.DAY_OF_MONTH).toString().padStart(2, '0')
            val month = getMonthShort(context, calendar.get(Calendar.MONTH))
            
            Pair(day, month)
        } catch (e: Exception) {
            Pair("", "")
        }
    }
    
    fun getMonthYear(context: Context, dateString: String): String {
        return try {
            val format = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val date = format.parse(dateString)
            val calendar = Calendar.getInstance()
            calendar.time = date ?: return ""
            
            val month = getMonthRussian(context, calendar.get(Calendar.MONTH))
            val year = calendar.get(Calendar.YEAR)
            
            "$month, $year"
        } catch (e: Exception) {
            ""
        }
    }

    fun getYear(dateString: String): String {
        return try {
            val format = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val date = format.parse(dateString)
            val calendar = Calendar.getInstance()
            calendar.time = date ?: return ""
            calendar.get(Calendar.YEAR).toString()
        } catch (e: Exception) {
            ""
        }
    }
    
    private fun getMonthShort(context: Context, month: Int): String {
        val monthsArray = context.resources.getStringArray(R.array.months_short)
        return if (month in monthsArray.indices) {
            monthsArray[month]
        } else {
            ""
        }
    }
    
    private fun getMonthRussian(context: Context, month: Int): String {
        val monthsArray = context.resources.getStringArray(R.array.months_russian)
        return if (month in monthsArray.indices) {
            monthsArray[month]
        } else {
            ""
        }
    }
}

