package com.rafli109.post5

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.rafli109.post5.databinding.ActivityAddPostBinding
import com.rafli109.post5.model.Post

class AddPostActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddPostBinding
    private var selectedImageUri: Uri? = null

    private val pickImageLauncher =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            uri?.let {
                selectedImageUri = it
                binding.ivPreview.setImageURI(it)
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddPostBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnPickImage.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        binding.btnSubmit.setOnClickListener {
            val username = binding.etUsername.text.toString().trim()
            val caption = binding.etCaption.text.toString().trim()

            if (username.isEmpty() || caption.isEmpty() || selectedImageUri == null) {
                Toast.makeText(this, "Isi semua kolom dan pilih gambar!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val post = Post(username, caption, selectedImageUri.toString())
            val intent = Intent()
            intent.putExtra("post", post)
            setResult(Activity.RESULT_OK, intent)
            finish()
        }
    }
}