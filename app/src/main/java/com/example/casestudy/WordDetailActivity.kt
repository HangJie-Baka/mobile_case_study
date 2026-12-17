package com.example.casestudy

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class WordDetailActivity: AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        // Super: a parent class
        // When writing super.onCreate(savedInstanceState), it asks the system to run the parent's version of onCreate too, before this.
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val wordId = intent.getLongExtra(EXTRA_WORD_ID, -1L)
        val word = loadWord(wordId)

        findViewById<TextView>(R.id.tvWord).text = word.title
        findViewById<TextView>(R.id.tvMeaning).text = word.meaning
        findViewById<TextView>(R.id.tvSynonym).text = word.synonym
        findViewById<TextView>(R.id.tvDetails).text = word.details

        findViewById<MaterialButton>(R.id.btnDone).setOnClickListener { confirmCompleted() }
        findViewById<MaterialButton>(R.id.btnUpdate).setOnClickListener { openEditForm(wordId) }
        findViewById<MaterialButton>(R.id.btnDelete).setOnClickListener { confirmDelete() }
    }

    private fun confirmDelete() {
        MaterialAlertDialogBuilder(this)
            .setTitle(R.string.confirm_delete_title)
            .setMessage(R.string.confirm_delete_message)
            .setNegativeButton(R.string.cancel, null)
            .setPositiveButton(R.string.delete) { _, _ ->}
            .show()
    }

    private fun confirmCompleted() {
        MaterialAlertDialogBuilder(this)
            .setTitle(R.string.confirm_completed_title)
            .setMessage(R.string.confirm_completed_message)
            .setNegativeButton(R.string.no, null)
            .setPositiveButton(R.string.yes) { _, _ ->}
            .show()
    }

    private fun openEditForm(wordId: Long) {

    }

    private fun loadWord(id: Long): Word = TODO("Room lookup")

    companion object {
        const val EXTRA_WORD_ID = "extra_word_id"
    }
}


data class Word(
    val id: Long = 0, // Long hold more value compare to Double.
    val title: String,
    val meaning: String,
    val synonym: String,
    val details: String,
    val completed: Boolean = false
)