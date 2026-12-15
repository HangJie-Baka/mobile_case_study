package com.example.mainsection

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView


class CommandAdapter(private val commands: List<Command>) :
    RecyclerView.Adapter<CommandAdapter.CommandViewHolder>() {

    // Holds the three TextViews of one card, so we only look them up once.
    class CommandViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textCommand: TextView = itemView.findViewById(R.id.textCommand)
        val textCategory: TextView = itemView.findViewById(R.id.textCategory)
        val textPurpose: TextView = itemView.findViewById(R.id.textPurpose)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CommandViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_command, parent, false)
        return CommandViewHolder(view)
    }


    override fun onBindViewHolder(holder: CommandViewHolder, position: Int) {
        val item = commands[position]
        holder.textCommand.text = item.command
        holder.textCategory.text = item.category
        holder.textPurpose.text = item.purpose
    }


    override fun getItemCount(): Int = commands.size
}
