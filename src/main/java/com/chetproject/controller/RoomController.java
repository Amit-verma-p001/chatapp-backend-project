package com.chetproject.controller;

import com.chetproject.entities.Message;
import com.chetproject.entities.Room;
import com.chetproject.service.RoomService;


import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/v1/rooms")
@CrossOrigin("http://localhost:5173")
@RequiredArgsConstructor

public class RoomController {

    private final RoomService roomService;

    // Create Room
    @PostMapping
    public ResponseEntity<Room> createRoom(@RequestBody String roomId) {
    roomId = roomId.trim();  
      Room room =  roomService.createRoom(roomId);
        return ResponseEntity.status(HttpStatus.CREATED).body(room);
    }

    // Join Room / Get Room
    @GetMapping("/{roomId}")
    public ResponseEntity<Room> getRoom(@PathVariable String roomId) {
        Room room = roomService.getRoom(roomId);

        if (room == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(room);
    }

    // Get messages with pagination
    @GetMapping("/{roomId}/messages")
    public ResponseEntity<List<Message>> getMessages(
            @PathVariable String roomId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        List<Message> messages = roomService.getPaginatedMessages(roomId, page, size);
        return ResponseEntity.ok(messages);
    }
}

