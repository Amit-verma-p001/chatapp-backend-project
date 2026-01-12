package com.chetproject.service;

import java.util.List;

import com.chetproject.entities.Message;
import com.chetproject.entities.Room;

public interface RoomService {

    
// create 
Room createRoom(String roomId);

// get room 
Room getRoom(String roomId);

 // get messages of room
    // List<Message> getMessagesOfRoom(String roomId);
    List<Message> getPaginatedMessages(String roomId, int page, int size);
}
