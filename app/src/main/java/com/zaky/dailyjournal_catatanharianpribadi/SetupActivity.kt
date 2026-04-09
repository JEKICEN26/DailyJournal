package com.zaky.dailyjournal_catatanharianpribadi

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SetupActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_setup)

        val etName = findViewById<EditText>(R.id.etSetupName)
        val btnSave = findViewById<Button>(R.id.btnSetupSave)

        btnSave.setOnClickListener {
            val name = etName.text.toString()
            if (name.isNotEmpty()) {
                val preferenceManager = PreferenceManager(this)
                preferenceManager.userName = name
                
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, "Silakan masukkan nama Anda", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
