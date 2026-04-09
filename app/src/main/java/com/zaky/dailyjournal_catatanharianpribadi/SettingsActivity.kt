package com.zaky.dailyjournal_catatanharianpribadi

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.appcompat.widget.SwitchCompat

class SettingsActivity : AppCompatActivity() {
    private lateinit var preferenceManager: PreferenceManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        preferenceManager = PreferenceManager(this)

        val etName = findViewById<EditText>(R.id.etSettingsName)
        val switchDarkMode = findViewById<SwitchCompat>(R.id.switchDarkMode)
        val switchReminder = findViewById<SwitchCompat>(R.id.switchReminder)
        val btnSave = findViewById<Button>(R.id.btnSaveSettings)

        // Load current values
        etName.setText(preferenceManager.userName)
        switchDarkMode.isChecked = preferenceManager.isDarkMode
        switchReminder.isChecked = preferenceManager.isReminderEnabled

        btnSave.setOnClickListener {
            val newName = etName.text.toString()
            if (newName.isNotEmpty()) {
                preferenceManager.userName = newName
                preferenceManager.isDarkMode = switchDarkMode.isChecked
                preferenceManager.isReminderEnabled = switchReminder.isChecked
                
                // Apply Dark Mode immediately
                if (switchDarkMode.isChecked) {
                    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
                } else {
                    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
                }
                
                Toast.makeText(this, "Pengaturan disimpan", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Nama tidak boleh kosong", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
