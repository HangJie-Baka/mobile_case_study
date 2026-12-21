package com.example.casestudy

import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.android.material.button.MaterialButton
import kotlinx.coroutines.launch

class KJActivity : AppCompatActivity() {

    private val dao by lazy { WordDatabase.getInstance(this).wordDao() }

    private var wordId: Long = -1L
    private var editingWord: Word? = null

    // Difficulty: Hard - Explanation: Initializes the add/update form, loads the existing word in edit mode and validates and saves the word to Room when the button is pressed.
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_kj)

        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etMeaning = findViewById<EditText>(R.id.etMeaning)
        val etSynonym = findViewById<EditText>(R.id.etSynonym)
        val etDetails = findViewById<EditText>(R.id.etDetails)
        val btnAdd = findViewById<MaterialButton>(R.id.btnAdd)

        wordId = intent.getLongExtra(WordDetailActivity.EXTRA_WORD_ID, -1L)

        if (wordId != -1L) {
            // EDIT MODE: load the word and fill the fields.
            findViewById<TextView>(R.id.tvFormTitle).setText(R.string.update_word)
            btnAdd.setText(R.string.update)

            lifecycleScope.launch {
                val word = dao.getById(wordId)
                if (word == null) {
                    finish()
                    return@launch
                }
                editingWord = word
                etTitle.setText(word.title)
                etMeaning.setText(word.meaning)
                etSynonym.setText(word.synonym)
                etDetails.setText(word.details)
            }
        }

        btnAdd.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val meaning = etMeaning.text.toString().trim()
            val synonym = etSynonym.text.toString().trim()
            val details = etDetails.text.toString().trim()

            // Error handling: do not save an empty word.
            if (title.isEmpty() || meaning.isEmpty()) {
                Toast.makeText(this, R.string.error_required, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val existing = editingWord
            lifecycleScope.launch {
                if (existing == null) {
                    if (wordId != -1L) return@launch // edit data still loading
                    dao.insert(
                        Word(title = title, meaning = meaning, synonym = synonym, details = details)
                    )
                } else {
                    dao.update(
                        existing.copy(
                            title = title,
                            meaning = meaning,
                            synonym = synonym,
                            details = details
                        )
                    )
                }
                finish() // only after the database work is done
            }
        }
    }
}
