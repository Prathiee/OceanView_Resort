package org.example.ovr.Controller;

import org.example.ovr.Entity.Room;
import org.example.ovr.Exception.ApiResponse;
import org.example.ovr.dto.RoomDTO;
import org.example.ovr.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/rooms")
@CrossOrigin
public class RoomController {

    @Autowired
    private RoomService roomService;

    // ===============================
    // ✅ Register a new room
    // ===============================
    @PostMapping("/add")
    public ResponseEntity<Room> registerRoom(@RequestBody RoomDTO roomDTO) {
        Room room = roomService.registerRoom(roomDTO);
        return ResponseEntity.status(201).body(room);
    }

    // ===============================
    // ✅ List all rooms
    // ===============================
    @GetMapping("/all")
    public ResponseEntity<List<Room>> listAllRooms() {
        List<Room> rooms = roomService.listRooms();
        return ResponseEntity.ok(rooms);
    }

    // ===============================
    @PutMapping("/{id}/book")
    public ResponseEntity<Room> markRoomBooked(@PathVariable int id) {
        try {
            Room room = roomService.markRoomBooked(id);
            return ResponseEntity.ok(room);
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(null);
        }
    }

    // ===============================
    // ✅ Mark room as Available
    // ===============================
    @PutMapping("/{id}/available")
    public ResponseEntity<Room> markRoomAvailable(@PathVariable int id) {
        try {
            Room room = roomService.markRoomAvailable(id);
            return ResponseEntity.ok(room);
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(null);
        }
    }
    // ===============================
    // ✅ Find a room by ID
    // ===============================
    @GetMapping("/{id}")
    public ResponseEntity<Room> findRoomById(@PathVariable int id) {
        return roomService.findRoom(id)
                .map(room -> ResponseEntity.ok(room))
                .orElse(ResponseEntity.status(404).build());
    }
}