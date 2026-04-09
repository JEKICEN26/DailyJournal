package com.zaky.dailyjournal_catatanharianpribadi

import android.content.Context
import java.text.SimpleDateFormat
import java.util.*

class JournalManager(private val context: Context) {
    private val encryptionKey = "PPM_SECRET_KEY"

    /**
     * Tantangan: Implementasi XOR cipher sederhana
     */
    private fun xorCipher(input: String): String {
        val output = StringBuilder()
        for (i in input.indices) {
            output.append((input[i].code xor encryptionKey[i % encryptionKey.length].code).toChar())
        }
        return output.toString()
    }

    /**
     * Kebutuhan 3 & 4: Simpan entri jurnal dengan tanggal otomatis ke Internal Storage
     */
    fun saveEntry(title: String, content: String) {
        val timestamp = SimpleDateFormat("yyyy-MM-dd_HH-mm-ss", Locale.getDefault()).format(Date())
        val filename = "journal_${timestamp}.txt"
        
        // Format isi sesuai Struktur Data: Line 1: Judul, Line 2: Tanggal, Line 3+: Isi
        val fullContent = "$title\n${Date()}\n\n$content"
        
        // Enkripsi sebelum simpan (Tantangan)
        val encryptedContent = xorCipher(fullContent)
        
        context.openFileOutput(filename, Context.MODE_PRIVATE).use {
            it.write(encryptedContent.toByteArray())
        }
    }

    /**
     * Kebutuhan 6: Daftar semua entri diurutkan berdasarkan tanggal terbaru
     */
    fun getAllEntries(): List<String> {
        return context.fileList()
            .filter { it.startsWith("journal_") }
            .sortedDescending()
    }

    /**
     * Kebutuhan 5: Membaca kembali entri jurnal
     */
    fun readEntry(filename: String): String {
        return try {
            val encryptedContent = context.openFileInput(filename).bufferedReader().readText()
            xorCipher(encryptedContent) // Dekripsi
        } catch (e: Exception) {
            "Gagal membaca file"
        }
    }

    fun deleteEntry(filename: String): Boolean {
        return context.deleteFile(filename)
    }

    /**
     * Helper untuk fitur Search: Mengambil judul dari file
     */
    fun getEntryTitle(filename: String): String {
        return try {
            val content = readEntry(filename)
            content.split("\n")[0]
        } catch (e: Exception) {
            filename
        }
    }
}
