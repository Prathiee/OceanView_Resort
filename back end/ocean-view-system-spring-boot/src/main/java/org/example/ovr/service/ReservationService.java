package org.example.ovr.service;

import jakarta.transaction.Transactional;
import org.example.ovr.Entity.Bill;
import org.example.ovr.Entity.Reservation;
import org.example.ovr.Entity.Room;
import org.example.ovr.dto.ReservationDTO;
import org.example.ovr.repository.ReservationRepository;
import org.example.ovr.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;
@Service
public class ReservationService {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private BillService billService;

    @Transactional
    public Reservation createReservation(ReservationDTO dto) {
        // ===== Validate dates =====
        if (dto.getCheckIn() == null || dto.getCheckOut() == null) {
            throw new RuntimeException("Check-In and Check-Out dates are required");
        }
        if (!dto.getCheckOut().isAfter(dto.getCheckIn())) {
            throw new RuntimeException("Check-Out must be after Check-In");
        }
        if (dto.getCheckIn().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Check-In date cannot be in the past");
        }

        // ===== Validate room availability =====
        Room room = roomRepository.findById(dto.getRoomNumber())
                .orElseThrow(() -> new RuntimeException("Room not found"));

        if (!"Available".equalsIgnoreCase(room.getAvailable().trim())) {
            throw new RuntimeException("Room is already booked");
        }

        // ===== Create reservation =====
        Reservation reservation = new Reservation();
        reservation.setCustomerName(dto.getCustomerName());
        reservation.setPhoneNumber(dto.getPhoneNumber());
        reservation.setIdType(dto.getIdType());
        reservation.setIdNumber(dto.getIdNumber());
        reservation.setGender(dto.getGender());
        reservation.setCountry(dto.getCountry());
        reservation.setCheckIn(dto.getCheckIn());
        reservation.setCheckOut(dto.getCheckOut());
        reservation.setRoom(room);
        Reservation savedReservation = reservationRepository.save(reservation);

        // ===== Update room status =====
        room.setAvailable("Booked");
        roomRepository.save(room);

        // ===== Generate bill with new PDF format =====
        createReservationBill(savedReservation, room);

        return savedReservation;
    }

    private void createReservationBill(Reservation reservation, Room room) {
        try {
            long nights = ChronoUnit.DAYS.between(
                    reservation.getCheckIn().toLocalDate(),
                    reservation.getCheckOut().toLocalDate()
            );
            if (nights == 0) nights = 1; // Minimum 1 night

            double roomTotal = room.getPrice() * nights;

            Bill bill = new Bill();
            bill.setReservationId(reservation.getId());
            bill.setRoomNumber(room.getRoomNumber());
            bill.setRoomPrice(room.getPrice());
            bill.setNumberOfDays(nights);
            bill.setTotalAmount(roomTotal);
            bill.setCreatedDate(LocalDateTime.now());

            Bill savedBill = billService.saveBill(bill);

            // Use the new modern PDF format
            billService.createPdfInvoice(savedBill);

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error generating reservation bill: " + e.getMessage());
        }
    }

    public List<Reservation> listAllReservations() {
        return reservationRepository.findAll();
    }

    public Optional<Reservation> getReservation(Long id) {
        return reservationRepository.findById(id);
    }

    public List<ReservationDTO> findReservationsByDate(LocalDate date) {
        return reservationRepository
                .findByCheckInBetween(date.atStartOfDay(), date.atTime(23, 59, 59))
                .stream()
                .map(this::mapToDTO)
                .toList();
    }



    private ReservationDTO mapToDTO(Reservation reservation) {
        ReservationDTO dto = new ReservationDTO();
        dto.setId(reservation.getId());
        dto.setCustomerName(reservation.getCustomerName());
        dto.setPhoneNumber(reservation.getPhoneNumber());
        dto.setIdType(reservation.getIdType());
        dto.setIdNumber(reservation.getIdNumber());
        dto.setGender(reservation.getGender());
        dto.setCountry(reservation.getCountry());
        dto.setRoomNumber(reservation.getRoom().getRoomNumber());
        dto.setCheckIn(reservation.getCheckIn());
        dto.setCheckOut(reservation.getCheckOut());
        return dto;
    }
}