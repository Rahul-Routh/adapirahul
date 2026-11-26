package com.rahul.adapirahul.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class InboxRequest {

    @JsonProperty("user_id")
    private Long userId;

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
}