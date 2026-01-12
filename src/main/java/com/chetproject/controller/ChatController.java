package com.chetproject.controller;

import org.springframework.messaging.handler.annotation.*;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.chetproject.entities.Message;
import com.chetproject.entities.Room;
import com.chetproject.payloed.MessageRequest;
import com.chetproject.reposetries.RoomRepo;

import jakarta.transaction.Transactional;

@Controller
@CrossOrigin("http://localhost:5173")
public class ChatController {

    private final RoomRepo repo;

    public ChatController(RoomRepo repo) {
        this.repo = repo;
    }

  @MessageMapping("/sendMessage/{roomId}")
   @SendTo("/topic/room/{roomId}")
@Transactional
    public Message sendMessage(@DestinationVariable String roomId, MessageRequest req) {
       Room room = repo.findByRoomId(roomId);


        if (room == null) {
            throw new RuntimeException("Room not found!");
        }
        Message msg = new Message(req.getContent(), req.getSender());
        msg.setRoom(room);
        room.getMessages().add(msg);
        repo.save(room);

        // return msg;
        return room.getMessages().get(room.getMessages().size() - 1);

    }
}
