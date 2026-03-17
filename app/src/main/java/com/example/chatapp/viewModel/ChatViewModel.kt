package com.example.chatapp.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.chatapp.data.ChatRepository
import com.example.chatapp.model.Message
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class ChatViewModel (
    private val repository: ChatRepository = ChatRepository()
) : ViewModel() {

    private val _messages = MutableLiveData<List<Message>>()
    val messages: LiveData<List<Message>> = _messages

    private val scope = CoroutineScope(Dispatchers.Main + Job())

    init {
        _messages.value = repository.getMessages()
    }

    fun sendMessage(text: String) {

        val userMessage = Message(text, true)
        repository.addMessage(userMessage)
        _messages.value = repository.getMessages()

        simulateReply()
    }

    private fun simulateReply() {
        scope.launch {
            delay(5000)

            val reply = Message("Thanks for your message! I'll get back to you shortly.", false)
            repository.addMessage(reply)

            _messages.value = repository.getMessages()
        }
    }
}