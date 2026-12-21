package com.example.casestudy

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.view.isVisible
import androidx.recyclerview.widget.RecyclerView


class WordAdapter(
    private val onClick: (Word) -> Unit // higher-order function: runs when a card is tapped
) : RecyclerView.Adapter<WordAdapter.WordViewHolder>() {

    private val words = mutableListOf<Word>()

    // Called by MainActivity whenever the visible list changes (search / sort / tab).
    fun submit(newWords: List<Word>) {
        words.clear()
        words.addAll(newWords)
        notifyDataSetChanged()
    }

    // Holds the TextViews of one card, so we only look them up once.
    class WordViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textTitle: TextView = itemView.findViewById(R.id.textTitle)
        val textSynonym: TextView = itemView.findViewById(R.id.textSynonym)
        val textDefinition: TextView = itemView.findViewById(R.id.textDefinition)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WordViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_word, parent, false)
        return WordViewHolder(view)
    }


    override fun onBindViewHolder(holder: WordViewHolder, position: Int) {
        val word = words[position]
        holder.textTitle.text = word.title
        holder.textSynonym.text = word.synonym
        // Hide the chip when a word has no synonym, instead of showing an empty blue box.
        holder.textSynonym.isVisible = word.synonym.isNotBlank()
        holder.textDefinition.text =
            holder.itemView.context.getString(R.string.definition, word.meaning)
        holder.itemView.setOnClickListener { onClick(word) }
    }


    override fun getItemCount(): Int = words.size
}