package com.chetproject.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.chetproject.entities.Message;
import com.chetproject.entities.Room;
import com.chetproject.reposetries.RoomRepo;
import com.chetproject.service.RoomService;
import lombok.AllArgsConstructor;
@Service
@AllArgsConstructor
public class  RoomServiceImpl implements RoomService {

    private final RoomRepo roomRepo;
    // create 
    @Override
    public Room createRoom(String roomId) {

        // if room are exists 
Room existsRoom = roomRepo.findByRoomId(roomId);

if (existsRoom != null) {
    return existsRoom; 
}

Room room = new Room();
room.setRoomId(roomId);
return roomRepo.save(room);
     
    }
//get room
    @Override
    public Room getRoom(String roomId) {
   return roomRepo.findByRoomId(roomId);
    }
// //get message
    @Override
    public List<Message> getPaginatedMessages(String roomId ,int page , int size ) {
    Room room = roomRepo.findByRoomId(roomId);

        if (room == null || room.getMessages()== null) {
        return List.of();
        }

        List<Message> messages = room.getMessages();
        int totalMessage = messages.size();
        int start = Math.max(totalMessage - ((page +1 )*size) , 0);
        int end = Math.max(totalMessage - (page* size), 0);

        if (start >= end) {
            return List.of();
        }
        return messages.subList(start, end);
    }
    
    // save message 
    public void saveMessages(String roomId , Message message){
     Room room = roomRepo.findByRoomId(roomId);


        if (room == null) {
            throw new RuntimeException("Not Found the Room");

        }
        message.setRoom(room); 
        room.getMessages().add(message);
        roomRepo.save(room);// sql me pura room update ho jae 

    }
    //get message
// @Override
// public List<Message> getPaginatedMessages(String roomId ,int page , int size ) {
//     Room room = roomRepo.findByRoomId(roomId);

//     if (room == null || room.getMessages()== null) {
//         return List.of();
//     }

//     return room.getMessages(); // return ALL messages
// }
// // save message 
// public void saveMessages(String roomId , Message message){
//     Room room = roomRepo.findByRoomId(roomId);

//     if (room == null) {
//         throw new RuntimeException("Not Found the Room");
//     }

//     message.setRoom(room);  
//     room.getMessages().add(message);
//     roomRepo.save(room);
// }

}

