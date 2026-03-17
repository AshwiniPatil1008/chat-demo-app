package com.example.chatapp.view

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.chatapp.R
import com.example.chatapp.adapter.ChatAdapter
import com.example.chatapp.databinding.ActivityMainBinding
import com.example.chatapp.viewModel.ChatViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    private val viewModel: ChatViewModel by viewModels()

    private val adapter = ChatAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecycler()

        observeMessages()

        binding.sendButton.setOnClickListener {

            val text = binding.messageInput.text.toString()

            if (text.isNotEmpty()) {
                viewModel.sendMessage(text)
                binding.messageInput.text.clear()
            }
        }
    }

    private fun setupRecycler() {
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun observeMessages() {
        viewModel.messages.observe(this) {
            adapter.submitList(it)
            binding.recyclerView.scrollToPosition(it.size - 1)
        }
    }
}
