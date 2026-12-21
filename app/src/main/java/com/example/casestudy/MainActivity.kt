package com.example.casestudy

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Word list (Peter) - sample data until Room is added.
        val words = listOf(
            Word(1L, "Hello", "A greeting used when you meet someone.", "Greeting",
                "Hello, nice to meet you."),
            Word(2L, "Ephemeral", "Lasting for a very short time.", "Short-lived",
                "The beauty of the sunset was ephemeral."),
            Word(3L, "Serendipity", "A happy discovery that happens by chance.", "Luck",
                "Finding that cafe was pure serendipity."),
            Word(4L, "Resilient", "Able to recover quickly from difficulty.", "Tough",
                "Children are often more resilient than adults."),
            Word(5L, "Meticulous", "Showing great attention to detail.", "Careful",
                "She kept meticulous notes during the experiment.")
        )

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        recyclerView.adapter = WordAdapter(words)
    }
}