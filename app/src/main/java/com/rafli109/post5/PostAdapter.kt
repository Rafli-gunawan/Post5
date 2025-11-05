package com.rafli109.post5

import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.PopupMenu
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.rafli109.post5.databinding.ItemPostBinding
import com.rafli109.post5.model.Post

class PostAdapter(private val posts: MutableList<Post>) :
    RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    var onEditClick: ((Post, Int) -> Unit)? = null
    var onDeleteClick: ((Int) -> Unit)? = null

    inner class PostViewHolder(val binding: ItemPostBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val binding = ItemPostBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PostViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = posts[position]
        holder.binding.tvUsername.text = post.username
        holder.binding.tvCaption.text = post.caption

        // Gambar utama
        if (!post.imageUri.isNullOrEmpty()) {
            holder.binding.ivPost.setImageURI(Uri.parse(post.imageUri))
        } else {
            holder.binding.ivPost.setImageResource(android.R.drawable.ic_menu_report_image)
        }

        // Foto profil user
        holder.binding.ivProfile.setImageResource(post.profileResId)

        holder.binding.ivMenu.setOnClickListener {
            val popup = PopupMenu(holder.itemView.context, it)
            popup.menuInflater.inflate(R.menu.menu_post, popup.menu)
            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.menu_edit -> {

                        onEditClick?.invoke(post, position)
                        true
                    }

                    R.id.menu_delete -> {
                        // 🔥 Panggil listener hapus
                        onDeleteClick?.invoke(position)

                        // 🔔 Tampilkan notifikasi
                        Toast.makeText(
                            holder.itemView.context,
                            "Postingan dihapus",
                            Toast.LENGTH_SHORT
                        ).show()

                        true
                    }

                    else -> false
                }
            }
            popup.show()
        }
    }

    override fun getItemCount(): Int = posts.size
}