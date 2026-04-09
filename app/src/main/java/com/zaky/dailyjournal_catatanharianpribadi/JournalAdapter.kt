package com.zaky.dailyjournal_catatanharianpribadi

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class JournalAdapter(
    private var entries: List<String>,
    private val journalManager: JournalManager,
    private val onItemClick: (String) -> Unit
) : RecyclerView.Adapter<JournalAdapter.JournalViewHolder>() {

    class JournalViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvTitle: TextView = view.findViewById(R.id.tvTitle)
        val tvDate: TextView = view.findViewById(R.id.tvDate)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): JournalViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_journal, parent, false)
        return JournalViewHolder(view)
    }

    override fun onBindViewHolder(holder: JournalViewHolder, position: Int) {
        val filename = entries[position]
        
        // Kebutuhan: Judul dari Line 1 isi file
        val title = journalManager.getEntryTitle(filename)
        
        // Format tanggal dari nama file agar sesuai spesifikasi (journal_YYYY-MM-DD_HH-mm-ss.txt)
        val dateDisplay = filename.removePrefix("journal_")
                                  .removeSuffix(".txt")
                                  .replace("_", " ")
        
        holder.tvTitle.text = title
        holder.tvDate.text = dateDisplay

        holder.itemView.setOnClickListener { onItemClick(filename) }
    }

    override fun getItemCount() = entries.size

    fun updateData(newEntries: List<String>) {
        entries = newEntries
        notifyDataSetChanged()
    }
}
