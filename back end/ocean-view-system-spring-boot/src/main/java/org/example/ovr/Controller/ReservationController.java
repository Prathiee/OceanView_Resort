package org.example.ovr.Controller;

import org.example.ovr.Entity.Bill;
import org.example.ovr.Entity.Reservation;
import org.example.ovr.Exception.ApiResponse;
import org.example.ovr.dto.ReservationDTO;
import org.example.ovr.service.BillService;
import org.example.ovr.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/reservations")
@CrossOrigin
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    @Autowired
    private BillService billService;

    // ===============================
    // ✅ Create a new reservation
    // ===============================
    @PostMapping("/add")
    public ApiResponse<ReservationDTO> createReservation(@RequestBody ReservationDTO dto) {
        try {
            Reservation reservation = reservationService.createReservation(dto);

            // Fetch the generated bill
            List<Bill> bills = billService.findBillsByReservation(reservation.getId());
            ReservationDTO resDto = new ReservationDTO(reservation);
            if (!bills.isEmpty()) {
                resDto.setBillPdfUrl(bills.get(0).getPdfUrl());
            }

            return new ApiResponse<>(200, "Reservation and bill created successfully", resDto);

        } catch (RuntimeException e) {
            return new ApiResponse<>(400, e.getMessage(), null);
        }
    }

    // ===============================
    // ✅ Get all reservations
    // ===============================
    @GetMapping("/all")
    public ApiResponse<List<ReservationDTO>> getAllReservations() {
        List<ReservationDTO> dtos = reservationService.listAllReservations()
                .stream()
                .map(reservation -> {
                    ReservationDTO dto = new ReservationDTO(reservation);
                    List<Bill> bills = billService.findBillsByReservation(reservation.getId());
                    if (!bills.isEmpty()) {
                        dto.setBillPdfUrl(bills.get(0).getPdfUrl());
                    }
                    return dto;
                })
                .collect(Collectors.toList());

        return new ApiResponse<>(200, "Success", dtos);
    }



    // ===============================
    // ✅ Search reservations by date
    // ===============================
    @GetMapping("/search")
    public ApiResponse<List<ReservationDTO>> searchReservationsByDate(@RequestParam String date) {
        try {
            LocalDate searchDate = LocalDate.parse(date);
            List<ReservationDTO> list = reservationService.findReservationsByDate(searchDate);
            return new ApiResponse<>(200, "Success", list);
        } catch (DateTimeParseException e) {
            return new ApiResponse<>(400, "Invalid date format. Use yyyy-MM-dd", null);
        }
    }

    // ===============================
    // ✅ Get reservation by ID
    // ===============================
    @GetMapping("/{id}")
    public ApiResponse<ReservationDTO> getReservationById(@PathVariable Long id) {
        Optional<Reservation> resOpt = reservationService.getReservation(id);
        if (resOpt.isPresent()) {
            ReservationDTO dto = new ReservationDTO(resOpt.get());

            // Include bill PDF URL if exists
            List<Bill> bills = billService.findBillsByReservation(id);
            if (!bills.isEmpty()) {
                dto.setBillPdfUrl(bills.get(0).getPdfUrl());
            }

            return new ApiResponse<>(200, "Success", dto);
        }
        return new ApiResponse<>(404, "Reservation not found", null);
    }
}