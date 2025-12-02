package com.example.linguaconnect.ui.chat

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.linguaconnect.R
import com.example.linguaconnect.data.db.entities.MessageEntity

class MessageAdapter(private val currentUserId: String) :
    ListAdapter<MessageEntity, MessageAdapter.MessageViewHolder>(DiffCallback()) {

    inner class MessageViewHolder(val view: View) : RecyclerView.ViewHolder(view) {
        fun bind(msg: MessageEntity) {
            val tvMessage = view.findViewById<TextView>(R.id.tvMessage)

            tvMessage.text = msg.text

            // Меняем фон в зависимости от того, кто отправил
            if (msg.isSentByCurrentUser) {
                tvMessage.setBackgroundResource(R.drawable.bg_message_sent)
            } else {
                tvMessage.setBackgroundResource(R.drawable.bg_message_received)
            }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<MessageEntity>() {
        override fun areItemsTheSame(old: MessageEntity, new: MessageEntity) = old.id == new.id
        override fun areContentsTheSame(old: MessageEntity, new: MessageEntity) = old == new
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MessageViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_message, parent, false)
        return MessageViewHolder(view)
    }

    override fun onBindViewHolder(holder: MessageViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}

