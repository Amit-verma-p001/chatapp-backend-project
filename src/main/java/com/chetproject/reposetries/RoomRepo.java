package com.chetproject.reposetries;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.chetproject.entities.Room;
@Repository
public interface RoomRepo extends JpaRepository<Room,Long> {
     Room findByRoomId(String roomId);
}
