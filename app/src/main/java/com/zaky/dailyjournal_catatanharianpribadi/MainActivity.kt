package com.zaky.dailyjournal_catatanharianpribadi

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {
    private lateinit var journalManager: JournalManager
    private lateinit var adapter: JournalAdapter
    private var allEntries: List<String> = listOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Setup Toolbar manual karena theme menggunakan NoActionBar
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        journalManager = JournalManager(this)
        
        val rvJournal = findViewById<RecyclerView>(R.id.rvJournal)
        val fabAdd = findViewById<FloatingActionButton>(R.id.fabAdd)

        allEntries = journalManager.getAllEntries()
        adapter = JournalAdapter(allEntries, journalManager) { filename ->
            val intent = Intent(this, ReadActivity::class.java)
            intent.putExtra("FILENAME", filename)
            startActivity(intent)
        }
        rvJournal.adapter = adapter

        fabAdd.setOnClickListener {
            startActivity(Intent(this, WriteActivity::class.java))
        }
        
        updateTitle()
    }

    private fun updateTitle() {
        val prefManager = PreferenceManager(this)
        supportActionBar?.title = "Halo, ${prefManager.userName}"
    }

    override fun onResume() {
        super.onResume()
        refreshList()
        updateTitle()
    }

    private fun refreshList() {
        allEntries = journalManager.getAllEntries()
        adapter.updateData(allEntries)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        
        val searchItem = menu?.findItem(R.id.action_search)
        val searchView = searchItem?.actionView as? SearchView
        
        searchView?.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                filterEntries(newText)
                return true
            }
        })
        
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_settings -> {
                startActivity(Intent(this, SettingsActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun filterEntries(query: String?) {
        if (query.isNullOrBlank()) {
            adapter.updateData(allEntries)
        } else {
            val filteredList = allEntries.filter { filename ->
                val title = journalManager.getEntryTitle(filename)
                title.contains(query, ignoreCase = true)
            }
            adapter.updateData(filteredList)
        }
    }
}
