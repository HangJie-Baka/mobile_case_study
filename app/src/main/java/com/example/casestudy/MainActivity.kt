package com.example.casestudy

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.core.widget.doAfterTextChanged
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.button.MaterialButton
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    // One database instance; lazy = created on first use.
    private val dao by lazy { WordDatabase.getInstance(this).wordDao() }

    private lateinit var adapter: WordAdapter
    private lateinit var emptyState: LinearLayout
    private lateinit var tvEmptyText: TextView
    private lateinit var recyclerView: RecyclerView

    // What the screen currently shows.
    private var allWords: List<Word> = emptyList()
    private var query: String = ""
    private var showCompleted: Boolean = false
    private var sortByTitle: Boolean = true
    private var ascending: Boolean = true

    // Difficulty: Normal - Explanation: Sets up the main screen, applies window insets and connects the list, search, sort dialog, add button, bottom tabs and Room observer.
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        recyclerView = findViewById(R.id.recyclerView)
        emptyState = findViewById(R.id.emptyState)
        tvEmptyText = findViewById(R.id.tvEmptyText)

        adapter = WordAdapter { word -> openDetails(word) }
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        // Search: every keystroke re-filters the list.
        findViewById<TextInputEditText>(R.id.searchInput).doAfterTextChanged { text ->
            query = text?.toString()?.trim().orEmpty()
            render()
        }

        // Sort button opens the dialog from Figure 1.
        findViewById<MaterialButton>(R.id.btnSort).setOnClickListener { showSortDialog() }

        // "Add New" button opens the empty form.
        findViewById<ExtendedFloatingActionButton>(R.id.fabAddNew).setOnClickListener {
            startActivity(Intent(this, KJActivity::class.java))
        }

        // Bottom tabs: New Word (not completed) / Completed Word.
        findViewById<BottomNavigationView>(R.id.bottomNav).setOnItemSelectedListener { item ->
            showCompleted = item.itemId == R.id.nav_completed_word
            render()
            true
        }

        // Room -> UI: runs on start and every time the table changes.
        dao.getAll().observe(this) { words ->
            allWords = words
            render()
        }
    }

    // Difficulty: Normal - Explanation: Filters words by tab and search query, sorts them, updates the RecyclerView and toggles the empty state.
    private fun render() {
        val visible = allWords
            .filter { it.completed == showCompleted }
            .filter {
                query.isEmpty() ||
                        it.title.contains(query, ignoreCase = true) ||
                        it.meaning.contains(query, ignoreCase = true)
            }
            .let { list ->
                val comparator: Comparator<Word> =
                    if (sortByTitle) compareBy { it.title.lowercase() }
                    else compareBy { it.createdAt }
                val ordered = list.sortedWith(comparator)
                if (ascending) ordered else ordered.reversed()
            }

        adapter.submit(visible)

        val isEmpty = visible.isEmpty()
        emptyState.isVisible = isEmpty
        recyclerView.isVisible = !isEmpty
        tvEmptyText.setText(
            if (allWords.isEmpty()) R.string.empty_state else R.string.empty_search
        )
    }

    // Difficulty: Easy - Explanation: Opens the details screen for the selected word by passing its id in an Intent.
    private fun openDetails(word: Word) {
        startActivity(
            Intent(this, WordDetailActivity::class.java)
                .putExtra(WordDetailActivity.EXTRA_WORD_ID, word.id)
        )
    }

    // Difficulty: Normal - Explanation: Shows the sort dialog, restores the current choices and applies the selected order and field when Done is tapped.
    private fun showSortDialog() {
        val view = layoutInflater.inflate(R.layout.dialog_sort, null)
        val rbAscending = view.findViewById<RadioButton>(R.id.rbAscending)
        val rbDescending = view.findViewById<RadioButton>(R.id.rbDescending)
        val rbTitle = view.findViewById<RadioButton>(R.id.rbTitle)
        val rbDate = view.findViewById<RadioButton>(R.id.rbDate)

        // Show the options that are active right now.
        if (ascending) rbAscending.isChecked = true else rbDescending.isChecked = true
        if (sortByTitle) rbTitle.isChecked = true else rbDate.isChecked = true

        val dialog = MaterialAlertDialogBuilder(this).setView(view).create()

        view.findViewById<MaterialButton>(R.id.btnDialogDone).setOnClickListener {
            ascending = rbAscending.isChecked
            sortByTitle = rbTitle.isChecked
            dialog.dismiss()
            render()
        }
        dialog.show()
    }
}
