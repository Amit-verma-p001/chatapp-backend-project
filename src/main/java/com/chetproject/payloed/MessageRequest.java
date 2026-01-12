package com.chetproject.payloed;

public class MessageRequest {
    private String roomId;
    private String content;
    private String sender;

    public MessageRequest(){}

    public String getRoomId() { return roomId; }
    public void setRoomId(String roomId) { this.roomId = roomId; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }
}

