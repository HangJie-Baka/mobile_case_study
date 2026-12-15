package com.example.mainsection

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Show the screen (activity_main.xml)
        setContentView(R.layout.activity_main)

        // 2. The list of cards. To add a card, add one more line.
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

        // 3. Find the RecyclerView in activity_main.xml
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        // 4. VERTICAL = cards one under another, scroll up and down
        recyclerView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)

        // 5. Connect the list to the RecyclerView
        recyclerView.adapter = CommandAdapter(commands)
    }
}