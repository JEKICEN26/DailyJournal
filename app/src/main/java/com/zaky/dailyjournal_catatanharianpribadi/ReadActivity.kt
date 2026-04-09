package com.zaky.dailyjournal_catatanharianpribadi

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ReadActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_read)

        val filename = intent.getStringExtra("FILENAME")
        if (filename != null) {
            val journalManager = JournalManager(this)
            val content = journalManager.readEntry(filename)
            findViewById<TextView>(R.id.tvFullContent).text = content
        }
    }
}
