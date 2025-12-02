package com.example.linguaconnect.ui.chats

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.linguaconnect.R
import com.example.linguaconnect.data.model.ChatItem

class ChatsAdapter(private val onClick: (String) -> Unit) :
    ListAdapter<ChatItem, ChatsAdapter.ChatViewHolder>(DiffCallback()) {

    inner class ChatViewHolder(val view: View) : RecyclerView.ViewHolder(view) {
        fun bind(chat: ChatItem) {
            val tvName = view.findViewById<TextView>(R.id.tvName)
            val tvLastMessage = view.findViewById<TextView>(R.id.tvLastMessage)
            val imgAvatar = view.findViewById<ImageView>(R.id.imgAvatar)

            tvName.text = chat.userName.ifEmpty { "Unknown User" }
            tvLastMessage.text = chat.lastMessage ?: "No messages yet"

            Glide.with(view.context)
                .load(chat.avatarUrl)
                .placeholder(R.drawable.user_placeholder)
                .circleCrop()
                .into(imgAvatar)

            view.setOnClickListener { onClick(chat.userId) }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<ChatItem>() {
        override fun areItemsTheSame(old: ChatItem, new: ChatItem) = old.userId == new.userId
        override fun areContentsTheSame(old: ChatItem, new: ChatItem) = old == new
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_chat, parent, false)
        return ChatViewHolder(view)
    }

    override fun onBindViewHolder(holder: ChatViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}

