@file:Suppress("unused", "UnusedImport")

package com.example.contextawarereminder

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit


class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val reminderText = findViewById<EditText>(R.id.etReminder)
        val minutesText = findViewById<EditText>(R.id.etMinutes)
        val saveBtn = findViewById<Button>(R.id.btnSave)

        saveBtn.setOnClickListener {
            val text = reminderText.text.toString()
            val minutes = minutesText.text.toString().toLongOrNull()

            if (text.isEmpty() || minutes == null) {
                Toast.makeText(this, "Enter valid data", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            scheduleReminder(text, minutes)
        }
    }

    private fun scheduleReminder(message: String, minutes: Long) {

        val work = OneTimeWorkRequestBuilder<ReminderWorker>()
            .setInitialDelay(minutes, TimeUnit.MINUTES)
            .build()

        WorkManager.getInstance(this).enqueue(work)

        Toast.makeText(this, "Reminder set", Toast.LENGTH_SHORT).show()
    }
}
