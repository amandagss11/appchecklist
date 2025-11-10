package com.example.checklist

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView

class ChecklistAdapter(
    private val onDeleteClick: (ChecklistItem) -> Unit,
    private val onCompletedClick: (ChecklistItem) -> Unit
) : ListAdapter<ChecklistItem, ChecklistAdapter.ChecklistViewHolder>(ChecklistItemDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChecklistViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.checklist_item, parent, false)
        return ChecklistViewHolder(view)
    }

    override fun onBindViewHolder(holder: ChecklistViewHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item, onDeleteClick, onCompletedClick)
    }

    class ChecklistViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val checkBox: CheckBox = itemView.findViewById(R.id.checkBox)
        private val productNameTextView: TextView = itemView.findViewById(R.id.productNameTextView)
        private val categoryTextView: TextView = itemView.findViewById(R.id.categoryTextView)
        private val quantityTextView: TextView = itemView.findViewById(R.id.quantityTextView)
        private val deleteButton: ImageButton = itemView.findViewById(R.id.deleteButton)

        fun bind(
            item: ChecklistItem,
            onDeleteClick: (ChecklistItem) -> Unit,
            onCompletedClick: (ChecklistItem) -> Unit
        ) {
            productNameTextView.text = item.productName
            categoryTextView.text = item.category
            quantityTextView.text = "Qtd: ${item.quantity}"
            checkBox.isChecked = item.isCompleted

            deleteButton.setOnClickListener { onDeleteClick(item) }
            
            checkBox.setOnClickListener { 
                onCompletedClick(item.copy(isCompleted = checkBox.isChecked))
            }
        }
    }
}

class ChecklistItemDiffCallback : DiffUtil.ItemCallback<ChecklistItem>() {
    override fun areItemsTheSame(oldItem: ChecklistItem, newItem: ChecklistItem): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: ChecklistItem, newItem: ChecklistItem): Boolean {
        return oldItem == newItem
    }
}
