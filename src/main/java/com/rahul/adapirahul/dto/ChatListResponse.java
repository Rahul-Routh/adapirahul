package com.rahul.adapirahul.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class ChatListResponse {

    @JsonProperty("status_code")
    private String statusCode;

    private String message;

    @JsonProperty("chat_list")
    private List<ChatListItem> chatList;

    public ChatListResponse(String statusCode, String message, List<ChatListItem> chatList) {
        this.statusCode = statusCode;
        this.message = message;
        this.chatList = chatList;
    }

    public String getStatusCode() { return statusCode; }
    public String getMessage() { return message; }
    public List<ChatListItem> getChatList() { return chatList; }
}