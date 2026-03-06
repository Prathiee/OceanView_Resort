/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import Api.ApiConfig;
import Api.ApiResponse;
import Api.Client;
import DTO.RoomDTO;
import java.util.Arrays;
import java.util.List;

public class RoomService {

    private static RoomService instance;

    private static final String BASE_URL = ApiConfig.BASE_URL + "/rooms";

    public static void setInstance(RoomService service) {
        instance = service;
    }

    private final Client client = new Client();

    private RoomService() {}

    public static RoomService getInstance() {
        if (instance == null) instance = new RoomService();
        return instance;
    }

    // ===============================
    // ✅ Add a new room
    // ===============================
    public ApiResponse<RoomDTO> addRoom(RoomDTO dto) {
        try {
            RoomDTO response = client.post(BASE_URL + "/add", dto, RoomDTO.class);
            ApiResponse<RoomDTO> result = new ApiResponse<>();
            result.setStatus(response != null ? 200 : 500);
            result.setMessage(response != null ? "Room added successfully" : "Failed to add room");
            result.setData(response);
            return result;
        } catch (Exception e) {
            e.printStackTrace();
            ApiResponse<RoomDTO> err = new ApiResponse<>();
            err.setStatus(500);
            err.setMessage("Failed to add room: " + e.getMessage());
            err.setData(null);
            return err;
        }
    }

    // ===============================
    // ✅ Get all rooms
    // ===============================
    public ApiResponse<List<RoomDTO>> getAllRooms() {
        try {
            RoomDTO[] response = client.get(BASE_URL + "/all", RoomDTO[].class);
            ApiResponse<List<RoomDTO>> result = new ApiResponse<>();
            result.setStatus(200);
            result.setMessage(response != null ? "Success" : "No rooms found");
            result.setData(response != null ? Arrays.asList(response) : List.of());
            return result;
        } catch (Exception e) {
            e.printStackTrace();
            ApiResponse<List<RoomDTO>> err = new ApiResponse<>();
            err.setStatus(500);
            err.setMessage("Failed to fetch rooms: " + e.getMessage());
            err.setData(List.of());
            return err;
        }
    }

    // ===============================
    // ✅ Filter rooms by bed type and availability
    // ===============================
    public List<RoomDTO> filterRooms(List<RoomDTO> rooms, String bedType, boolean onlyAvailable) {
        return rooms.stream()
                .filter(room -> room.getBedType().equalsIgnoreCase(bedType))
                .filter(room -> !onlyAvailable || "Available".equalsIgnoreCase(room.getAvailable()))
                .toList();
    }

     public ApiResponse<RoomDTO> markRoomBooked(int roomNumber) {
        try {
            System.out.println("[DEBUG] Marking room as Booked: " + roomNumber);
            RoomDTO response = client.put(BASE_URL + "/" + roomNumber + "/book", null, RoomDTO.class);
            ApiResponse<RoomDTO> result = new ApiResponse<>();
            result.setStatus(response != null ? 200 : 500);
            result.setMessage(response != null ? "Room marked as Booked" : "Failed to update room");
            result.setData(response);
            System.out.println("[DEBUG] markRoomBooked response: " + result.getMessage());
            return result;
        } catch (Exception e) {
            e.printStackTrace();
            ApiResponse<RoomDTO> err = new ApiResponse<>();
            err.setStatus(500);
            err.setMessage("Failed to mark room as booked: " + e.getMessage());
            err.setData(null);
            System.out.println("[DEBUG] Exception in markRoomBooked: " + e.getMessage());
            return err;
        }
    }

    // ===============================
    // ✅ Mark room as Available
    // ===============================
    public ApiResponse<RoomDTO> markRoomAvailable(int roomNumber) {
        try {
            System.out.println("[DEBUG] Marking room as Available: " + roomNumber);
            RoomDTO response = client.put(BASE_URL + "/" + roomNumber + "/available", null, RoomDTO.class);
            ApiResponse<RoomDTO> result = new ApiResponse<>();
            result.setStatus(response != null ? 200 : 500);
            result.setMessage(response != null ? "Room marked as Available" : "Failed to update room");
            result.setData(response);
            System.out.println("[DEBUG] markRoomAvailable response: " + result.getMessage());
            return result;
        } catch (Exception e) {
            e.printStackTrace();
            ApiResponse<RoomDTO> err = new ApiResponse<>();
            err.setStatus(500);
            err.setMessage("Failed to mark room as available: " + e.getMessage());
            err.setData(null);
            System.out.println("[DEBUG] Exception in markRoomAvailable: " + e.getMessage());
            return err;
        }
    }
}