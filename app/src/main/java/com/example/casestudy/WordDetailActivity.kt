package com.example.casestudy

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.launch

class WordDetailActivity : AppCompatActivity() {

    private val dao by lazy { WordDatabase.getInstance(this).wordDao() }

    private var word: Word? = null
    private var wordId: Long = -1L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        wordId = intent.getLongExtra(EXTRA_WORD_ID, -1L)
        if (wordId == -1L) {
            finish()
            return
        }

        // Back arrow in the toolbar.
        findViewById<MaterialToolbar>(R.id.toolbar).setNavigationOnClickListener { finish() }

        // Room -> UI. Runs again automatically after the word is updated or completed.
        dao.observeWord(wordId).observe(this) { loaded ->
            if (loaded == null) {
                finish()
                return@observe
            }
            word = loaded
            findViewById<TextView>(R.id.tvWord).text = loaded.title
            findViewById<TextView>(R.id.tvMeaning).text = loaded.meaning
            findViewById<TextView>(R.id.tvSynonym).text = loaded.synonym
            findViewById<TextView>(R.id.tvDetails).text = loaded.details
        }

        findViewById<MaterialButton>(R.id.btnDone).setOnClickListener { confirmCompleted() }
        findViewById<MaterialButton>(R.id.btnUpdate).setOnClickListener { openEditForm() }
        findViewById<MaterialButton>(R.id.btnDelete).setOnClickListener { confirmDelete() }
    }

    private fun openEditForm() {
        startActivity(
            Intent(this, KJActivity::class.java)
                .putExtra(EXTRA_WORD_ID, wordId)
        )
    }

    private fun confirmDelete() {
        val current = word ?: return
        MaterialAlertDialogBuilder(this)
            .setTitle(R.string.confirm_delete_title)
            .setMessage(R.string.confirm_delete_message)
            .setNegativeButton(R.string.cancel, null)
            .setPositiveButton(R.string.delete) { _, _ ->
                lifecycleScope.launch {
                    dao.delete(current)
                    finish()
                }
            }
            .show()
    }

    private fun confirmCompleted() {
        val current = word ?: return
        if (current.completed) {
            Toast.makeText(this, R.string.already_completed, Toast.LENGTH_SHORT).show()
            return
        }
        MaterialAlertDialogBuilder(this)
            .setTitle(R.string.confirm_completed_title)
            .setMessage(R.string.confirm_completed_message)
            .setNegativeButton(R.string.no, null)
            .setPositiveButton(R.string.yes) { _, _ ->
                lifecycleScope.launch {
                    dao.update(current.copy(completed = true))
                    finish()
                }
            }
            .show()
    }

    companion object {
        const val EXTRA_WORD_ID = "extra_word_id"
    }
}