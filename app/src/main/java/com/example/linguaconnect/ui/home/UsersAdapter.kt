package com.example.linguaconnect.ui.home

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
import com.example.linguaconnect.data.db.entities.UserEntity

class UsersAdapter(private val onClick: (UserEntity) -> Unit) :
    ListAdapter<UserEntity, UsersAdapter.UserViewHolder>(DiffCallback()) {

    inner class UserViewHolder(val view: View) : RecyclerView.ViewHolder(view) {
        fun bind(user: UserEntity) {
            val tvName = view.findViewById<TextView>(R.id.tvName)
            val tvCountry = view.findViewById<TextView>(R.id.tvCountry)
            val imgAvatar = view.findViewById<ImageView>(R.id.imgAvatar)

            tvName.text = "${user.firstName} ${user.lastName}"
            tvCountry.text = user.country ?: "Unknown"

            Glide.with(view.context)
                .load(user.avatarUrl)
                .placeholder(R.drawable.user_placeholder)
                .circleCrop()
                .into(imgAvatar)

            view.setOnClickListener { onClick(user) }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<UserEntity>() {
        override fun areItemsTheSame(old: UserEntity, new: UserEntity) = old.id == new.id
        override fun areContentsTheSame(old: UserEntity, new: UserEntity) = old == new
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_user, parent, false)
        return UserViewHolder(view)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}

