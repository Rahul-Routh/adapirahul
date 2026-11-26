package com.rahul.adapirahul.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.rahul.adapirahul.model.Message;
import java.util.List;

public class MessageListResponse {

    @JsonProperty("status_code")
    private String statusCode;

    private String message;

    @JsonProperty("messages")
    private List<Message> messages;

    public MessageListResponse(String statusCode, String message, List<Message> messages) {
        this.statusCode = statusCode;
        this.message = message;
        this.messages = messages;
    }

    public String getStatusCode() { return statusCode; }
    public String getMessage() { return message; }
    public List<Message> getMessages() { return messages; }
}