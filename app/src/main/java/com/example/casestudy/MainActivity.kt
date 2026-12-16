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

        // Command list (Peter)
        val commands = listOf(
            Command("git rebase -i HEAD~3", "Rewrite the last 3 commits interactively.", "Git"),
            Command("docker ps -a", "List all containers, including stopped ones.", "Docker"),
            Command("chmod +x script.sh", "Make a file executable.", "Linux"),
            Command("git stash pop", "Restore the latest stashed changes.", "Git"),
            Command("git status", "Show which files are changed.", "Git"),
            Command("docker images", "List all images.", "Docker"),
            Command("ls -la", "List all files, including hidden ones.", "Linux"),
            Command("df -h", "Show free disk space.", "Linux")
        )

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        recyclerView.adapter = CommandAdapter(commands)
    }
}