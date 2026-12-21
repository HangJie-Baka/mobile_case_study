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

    // Difficulty: Easy - Explanation: Replaces the adapter's word list with the filtered and sorted result and refreshes the RecyclerView.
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

    // Difficulty: Easy - Explanation: Inflates one word card layout and wraps it in a WordViewHolder.
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WordViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_word, parent, false)
        return WordViewHolder(view)
    }


    // Difficulty: Easy - Explanation: Binds a word's title, synonym and definition to a card and sets its click handler.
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


    // Difficulty: Easy - Explanation: Returns how many words are currently displayed in the list.
    override fun getItemCount(): Int = words.size
}
