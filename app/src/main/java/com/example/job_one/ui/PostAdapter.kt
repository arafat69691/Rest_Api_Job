package com.example.job_one.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.job_one.databinding.ItemPostBinding
import com.example.job_one.model.Post

class PostAdapter(private val list : List<Post>): RecyclerView.Adapter<PostAdapter.PostViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PostViewHolder {
        val binding = ItemPostBinding.inflate(LayoutInflater.from(parent.context)
        ,parent,
        false
        )
        return PostViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: PostViewHolder,
        position: Int
    ) {
       val item = list[position]
        holder.binding.textTitle.text = item.title
        holder.binding.textBody.text = item.body
    }

    override fun getItemCount() = list.size

    inner class PostViewHolder(val binding: ItemPostBinding): RecyclerView.ViewHolder(binding.root) {

    }
}