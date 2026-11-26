package com.rahul.adapirahul.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDateTime;

public class ChatListItem {

    @JsonProperty("user_id")
    private Long userId;

    private String name;
    private String email;

    @JsonProperty("profile_image")
    private String profileImage;

    @JsonProperty("last_message")
    private String lastMessage;

    @JsonProperty("last_message_time")
    private LocalDateTime lastMessageTime;

    @JsonProperty("last_sender_id")
    private Long lastSenderId;

    @JsonProperty("unread_count")
    private Long unreadCount;

    public ChatListItem(Long userId, String name, String email, String profileImage,
                        String lastMessage, LocalDateTime lastMessageTime,
                        Long lastSenderId, Long unreadCount) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.profileImage = profileImage;
        this.lastMessage = lastMessage;
        this.lastMessageTime = lastMessageTime;
        this.lastSenderId = lastSenderId;
        this.unreadCount = unreadCount;
    }

    public Long getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getProfileImage() { return profileImage; }
    public String getLastMessage() { return lastMessage; }
    public LocalDateTime getLastMessageTime() { return lastMessageTime; }
    public Long getLastSenderId() { return lastSenderId; }
    public Long getUnreadCount() { return unreadCount; }
}