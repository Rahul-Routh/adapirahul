package com.rahul.adapirahul.controller;

import com.rahul.adapirahul.dto.ApiResponse;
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

    @GetMapping("/chat")
    public ResponseEntity<MessageListResponse> getChatHistory(
            @RequestParam("user1") Long user1,
            @RequestParam("user2") Long user2) {

        List<Message> chat = messageRepository.findChatBetweenUsers(user1, user2);

        boolean updated = false;
        for (Message m : chat) {
            if (m.getReceiverId().equals(user1) && Boolean.FALSE.equals(m.getIsRead())) {
                m.setIsRead(true);
                updated = true;
            }
        }
        if (updated) {
            messageRepository.saveAll(chat);
        }

        return ResponseEntity.ok(new MessageListResponse("200", "Success", chat));
    }

    @GetMapping("/inbox/{userId}")
    public ResponseEntity<MessageListResponse> getUserInbox(@PathVariable Long userId) {
        List<Message> messages = messageRepository.findAllByUserId(userId);
        return ResponseEntity.ok(new MessageListResponse("200", "Success", messages));
    }
}