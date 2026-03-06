package org.example.ovr.service;


import jakarta.transaction.Transactional;
import org.example.ovr.Entity.Room;
import org.example.ovr.dto.RoomDTO;
import org.example.ovr.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoomService {

    @Autowired
    private RoomRepository roomRepository;

    // ===============================
    // ✅ Add or register a new room
    // ===============================
    public Room registerRoom(RoomDTO dto) {
        Room room = new Room();
        room.setRoomNumber(dto.getRoomNumber());
        room.setAvailable(dto.getAvailable());
        room.setCheckStatus(dto.getCheckStatus());
        room.setBedType(dto.getBedType());
        room.setDescription(dto.getDescription());
        room.setPrice(dto.getPrice());
        return roomRepository.save(room);
    }

    // ===============================
    // ✅ List all rooms
    // ===============================
    public List<Room> listRooms() {
        return roomRepository.findAll();
    }

    @Transactional
    public Room markRoomBooked(int roomNumber) {
        Room room = roomRepository.findById(roomNumber)
                .orElseThrow(() -> new RuntimeException("Room not found: " + roomNumber));

        room.setAvailable("Booked");
        return roomRepository.save(room);
    }

    // ===============================
    // ✅ Mark room as Available
    // ===============================
    @Transactional
    public Room markRoomAvailable(int roomNumber) {
        Room room = roomRepository.findById(roomNumber)
                .orElseThrow(() -> new RuntimeException("Room not found: " + roomNumber));

        room.setAvailable("Available");
        return roomRepository.save(room);
    }

    // ===============================
    // ✅ Find room by its number/ID
    // ===============================
    public Optional<Room> findRoom(int roomNumber) {
        return roomRepository.findById(roomNumber);
    }
}