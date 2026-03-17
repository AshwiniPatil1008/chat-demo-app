package com.example.chatapp.data

import com.example.chatapp.model.Message

class ChatRepository {

    private val messages = mutableListOf<Message>()

    fun getMessages(): List<Message> {
        return messages
    }

    fun addMessage(message: Message) {
        messages.add(message)
    }
}