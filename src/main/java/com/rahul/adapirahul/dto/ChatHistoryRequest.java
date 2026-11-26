package com.rahul.adapirahul.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ChatHistoryRequest {

    @JsonProperty("user1")
    private Long user1;

    @JsonProperty("user2")
    private Long user2;

    public Long getUser1() { return user1; }
    public void setUser1(Long user1) { this.user1 = user1; }

    public Long getUser2() { return user2; }
    public void setUser2(Long user2) { this.user2 = user2; }
}