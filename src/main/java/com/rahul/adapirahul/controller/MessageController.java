package com.rahul.adapirahul.controller;

import com.rahul.adapirahul.dto.ApiResponse;
import com.rahul.adapirahul.dto.ChatHistoryRequest;
import com.rahul.adapirahul.dto.InboxRequest;
import com.rahul.adapirahul.dto.MessageListResponse;
import com.rahul.adapirahul.dto.SendMessageRequest;
import com.rahul.adapirahul.model.Message;
import com.rahul.adapirahul.repository.MessageRepository;
import com.rahul.adapirahul.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    @Autowired
    private MessageRepository messageRepository;

    @Autowired
    private UserRepository userRepository;

    // 1. Send a message from User A to User B
    @PostMapping("/send")
    public ResponseEntity<?> sendMessage(@RequestBody SendMessageRequest request) {
        if (request.getSenderId() == null || request.getReceiverId() == null ||
                request.getContent() == null || request.getContent().isBlank()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse("400", "sender_id, receiver_id, and content are required"));
        }

        if (!userRepository.existsById(request.getSenderId()) || !userRepository.existsById(request.getReceiverId())) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse("404", "Sender or Receiver user not found"));
        }

        Message message = new Message(request.getSenderId(), request.getReceiverId(), request.getContent().trim());
        Message saved = messageRepository.save(message);

        return ResponseEntity.ok(new MessageListResponse("200", "Message sent", List.of(saved)));
    }

    // 2. Get 1-on-1 chat history between two users (JSON Body)
    @PostMapping("/chat")
    public ResponseEntity<?> getChatHistory(@RequestBody ChatHistoryRequest request) {
        if (request.getUser1() == null || request.getUser2() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse("400", "user1 and user2 are required"));
        }

        List<Message> chat = messageRepository.findChatBetweenUsers(request.getUser1(), request.getUser2());

        boolean updated = false;
        for (Message m : chat) {
            if (m.getReceiverId().equals(request.getUser1()) && Boolean.FALSE.equals(m.getIsRead())) {
                m.setIsRead(true);
                updated = true;
            }
        }
        if (updated) {
            messageRepository.saveAll(chat);
        }

        return ResponseEntity.ok(new MessageListResponse("200", "Success", chat));
    }

    // 3. Get all messages for a specific user / Inbox (JSON Body)
    @PostMapping("/inbox")
    public ResponseEntity<?> getUserInbox(@RequestBody InboxRequest request) {
        if (request.getUserId() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse("400", "user_id is required"));
        }

        List<Message> messages = messageRepository.findAllByUserId(request.getUserId());
        return ResponseEntity.ok(new MessageListResponse("200", "Success", messages));
    }
}