package com.cricket.crickherostask.presentation.features.scoring.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.cricket.crickherostask.databinding.ItemQuickOptionBinding

data class QuickOption(val iconRes: Int, val title: String)

class QuickOptionsAdapter(
    private val options: List<QuickOption>,
    private val onClick: (QuickOption) -> Unit
) : RecyclerView.Adapter<QuickOptionsAdapter.OptionViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OptionViewHolder {
        val binding = ItemQuickOptionBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return OptionViewHolder(binding)
    }

    override fun onBindViewHolder(holder: OptionViewHolder, position: Int) {
        val option = options[position]
        holder.binding.tvOptionTitle.text = option.title
        holder.binding.ivOptionIcon.setImageResource(option.iconRes)
        holder.binding.root.setOnClickListener { onClick(option) }
    }

    override fun getItemCount(): Int = options.size

    inner class OptionViewHolder(val binding: ItemQuickOptionBinding) : RecyclerView.ViewHolder(binding.root)
}