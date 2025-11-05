package com.rafli109.post5

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.rafli109.post5.databinding.ActivityMainBinding
import com.rafli109.post5.model.Post
import com.rafli109.post5.model.Story

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val posts = mutableListOf<Post>()
    private lateinit var adapter: PostAdapter

    // menerima hasil dari AddPostActivity
    private val addPostLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data = result.data
            val newPost = data?.getParcelableExtra<Post>("post")
            newPost?.let {
                posts.add(0, it)
                adapter.notifyItemInserted(0)
                binding.rvPosts.scrollToPosition(0)

                Toast.makeText(this, "Postingan diperbarui!", Toast.LENGTH_SHORT).show()

            }
        }
    }
    private val editPostLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val data = result.data
                val updatedPost = data?.getParcelableExtra<Post>("post")
                val position = data?.getIntExtra("position", -1) ?: -1

                if (updatedPost != null && position != -1) {
                    posts[position] = updatedPost
                    adapter.notifyItemChanged(position)

                    Toast.makeText(this, "Postingan diperbarui!", Toast.LENGTH_SHORT).show()

                }
            }
        }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        // ======== Story section ========
        val stories = listOf(
            Story("alexsander", R.drawable.ic_person),
            Story("napoleon", R.drawable.ic_person),
            Story("hitler", R.drawable.ic_person),
            Story("elon musk", R.drawable.ic_person),
            Story("bill gates", R.drawable.ic_person)
        )

        val storyAdapter = StoryAdapter(stories)
        binding.rvStories.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.rvStories.adapter = storyAdapter


        // ====== Tambahkan beberapa postingan awal ======
        posts.add(Post("hampuk", "jalanan pagi yang carah!", getDrawableUri(R.drawable.keadaanpagi
        )))
        posts.add(Post("depuk", "melihat senja dengan orang terkasih!", getDrawableUri(R.drawable.senja)))
        posts.add(Post("rapuk", "Kesendirian adalah kata lain untuk kebahagiaan", getDrawableUri(R.drawable.alone)))

        // ====== Inisialisasi adapter & RecyclerView ======
        adapter = PostAdapter(posts)
        binding.rvPosts.layoutManager = LinearLayoutManager(this)
        binding.rvPosts.adapter = adapter

        // 🟦 ====== Tombol tambah post (FAB) ======
        binding.fabAdd.setOnClickListener {
            val intent = Intent(this, AddPostActivity::class.java)
            addPostLauncher.launch(intent)
        }
        adapter.onEditClick = { post, position ->
            // Buka activity edit
            val intent = Intent(this, EditPostActivity::class.java)
            intent.putExtra("post", post)
            intent.putExtra("position", position)
            editPostLauncher.launch(intent)
        }

        adapter.onDeleteClick = { position ->
            posts.removeAt(position)
            adapter.notifyItemRemoved(position)
        }

    }

    // Fungsi bantu: ubah resource drawable ke URI string
    private fun getDrawableUri(resourceId: Int): String {
        return "android.resource://$packageName/$resourceId"
    }
}