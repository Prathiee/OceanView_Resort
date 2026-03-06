package Service;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import Api.ApiConfig;
import DTO.ReservationDTO;
import Api.ApiResponse;
import Api.Client;
import aj.org.objectweb.asm.TypeReference;
import java.time.LocalDateTime;

import java.util.Arrays;
import java.util.List;
import java.util.Map;


/**
 * ReservationService handles all reservation-related API calls using the simple Client.
 */
public class ReservationService {

    // Singleton instance
    private static ReservationService instance;

    // Base URL for reservation endpoints
    private static final String BASE_URL = ApiConfig.BASE_URL + "/reservations";

    // Simple HTTP client
    private final Client client = new Client();

    // Private constructor
    private ReservationService() {}

    // Singleton getter
    public static ReservationService getInstance() {
        if (instance == null) instance = new ReservationService();
        return instance;
    }

   public ApiResponse<List<ReservationDTO>> getAllReservations() {
    try {
        ApiResponse<?> rawResponse = client.get(BASE_URL + "/all", ApiResponse.class);

        ApiResponse<List<ReservationDTO>> result = new ApiResponse<>();
        result.setStatus(rawResponse.getStatus());
        result.setMessage(rawResponse.getMessage());

        if (rawResponse.getData() != null) {
            List<?> list = (List<?>) rawResponse.getData();
            List<ReservationDTO> dtos = list.stream().map(obj -> {
                @SuppressWarnings("unchecked")
                var map = (Map<String, Object>) obj;
                ReservationDTO dto = new ReservationDTO();
                dto.setId(((Number) map.get("id")).longValue());
                dto.setCustomerName((String) map.get("customerName"));
                dto.setIdType((String) map.get("idType"));
                dto.setIdNumber((String) map.get("idNumber"));
                dto.setGender((String) map.get("gender"));
                dto.setCountry((String) map.get("country"));
                dto.setRoomNumber(((Number) map.get("roomNumber")).intValue());
                dto.setCheckIn(LocalDateTime.parse((String) map.get("checkIn")));
                dto.setCheckOut(LocalDateTime.parse((String) map.get("checkOut")));
                dto.setPhoneNumber((String) map.get("phoneNumber"));
                dto.setBillPdfUrl((String) map.get("billPdfUrl"));
                return dto;
            }).toList();

            result.setData(dtos);
        } else {
            result.setData(List.of());
        }

        return result;

    } catch (Exception e) {
        e.printStackTrace();
        ApiResponse<List<ReservationDTO>> err = new ApiResponse<>();
        err.setStatus(500);
        err.setMessage("Failed to fetch reservations: " + e.getMessage());
        err.setData(List.of());
        return err;
    }
}
public ApiResponse<List<ReservationDTO>> searchByDate(String date) {
    try {
        ApiResponse<?> rawResponse = client.get(BASE_URL + "/search?date=" + date, ApiResponse.class);

        ApiResponse<List<ReservationDTO>> result = new ApiResponse<>();
        result.setStatus(rawResponse.getStatus());
        result.setMessage(rawResponse.getMessage());

        if (rawResponse.getData() != null) {
            List<?> list = (List<?>) rawResponse.getData();

            List<ReservationDTO> dtos = list.stream().map(obj -> {
                @SuppressWarnings("unchecked")
                Map<String, Object> map = (Map<String, Object>) obj;
                ReservationDTO dto = new ReservationDTO();
                dto.setId(((Number) map.get("id")).longValue());
                dto.setCustomerName((String) map.get("customerName"));
                dto.setIdType((String) map.get("idType"));
                dto.setIdNumber((String) map.get("idNumber"));
                dto.setGender((String) map.get("gender"));
                dto.setCountry((String) map.get("country"));
                dto.setRoomNumber(((Number) map.get("roomNumber")).intValue());
                dto.setCheckIn(LocalDateTime.parse((String) map.get("checkIn")));
                dto.setCheckOut(LocalDateTime.parse((String) map.get("checkOut")));
                dto.setPhoneNumber((String) map.get("phoneNumber"));
                dto.setBillPdfUrl((String) map.get("billPdfUrl"));
                return dto;
            }).toList();

            result.setData(dtos);
        } else {
            result.setData(List.of());
        }

        return result;

    } catch (Exception e) {
        e.printStackTrace();
        ApiResponse<List<ReservationDTO>> err = new ApiResponse<>();
        err.setStatus(500);
        err.setMessage("Failed to search reservations: " + e.getMessage());
        err.setData(List.of());
        return err;
    }
}
    
    
    
public ApiResponse<ReservationDTO> addReservation(ReservationDTO dto) {
    try {
        // Call the backend and get a raw ApiResponse (data is Object)
        ApiResponse<?> rawResponse = client.post(BASE_URL + "/add", dto, ApiResponse.class);

        // Create a typed ApiResponse<ReservationDTO>
        ApiResponse<ReservationDTO> result = new ApiResponse<>();
        result.setStatus(rawResponse.getStatus());
        result.setMessage(rawResponse.getMessage());

        // Cast data to ReservationDTO safely
        if (rawResponse.getData() != null) {
            // Assuming your client deserializes 'data' as a LinkedHashMap
            // Convert to ReservationDTO manually
            Map<?, ?> dataMap = (Map<?, ?>) rawResponse.getData();

            ReservationDTO resDto = new ReservationDTO();
            resDto.setId(((Number) dataMap.get("id")).longValue());
            resDto.setCustomerName((String) dataMap.get("customerName"));
            resDto.setIdType((String) dataMap.get("idType"));
            resDto.setIdNumber((String) dataMap.get("idNumber"));
            resDto.setGender((String) dataMap.get("gender"));
            resDto.setCountry((String) dataMap.get("country"));
            resDto.setRoomNumber(((Number) dataMap.get("roomNumber")).intValue());
            resDto.setCheckIn(LocalDateTime.parse((String) dataMap.get("checkIn")));
            resDto.setCheckOut(LocalDateTime.parse((String) dataMap.get("checkOut")));
            resDto.setPhoneNumber((String) dataMap.get("phoneNumber"));
            resDto.setBillPdfUrl((String) dataMap.get("billPdfUrl"));

            result.setData(resDto);
        } else {
            result.setData(null);
        }

        return result;

    } catch (Exception e) {
        e.printStackTrace();
        ApiResponse<ReservationDTO> err = new ApiResponse<>();
        err.setStatus(500);
        err.setMessage("Failed to add reservation: " + e.getMessage());
        err.setData(null);
        return err;
    }
}
    // ===== GET RESERVATION BY ID =====
    public ApiResponse<ReservationDTO> getReservationById(Long id) {
        try {
            ReservationDTO response = client.get(BASE_URL + "/" + id, ReservationDTO.class);
            ApiResponse<ReservationDTO> result = new ApiResponse<>();
            result.setStatus(response != null ? 200 : 404);
            result.setMessage(response != null ? "Success" : "Reservation not found");
            result.setData(response);
            return result;
        } catch (Exception e) {
            e.printStackTrace();
            ApiResponse<ReservationDTO> err = new ApiResponse<>();
            err.setStatus(500);
            err.setMessage("Failed to fetch reservation: " + e.getMessage());
            err.setData(null);
            return err;
        }
    }
}