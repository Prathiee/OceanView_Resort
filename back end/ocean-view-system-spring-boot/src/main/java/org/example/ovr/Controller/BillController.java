package org.example.ovr.Controller;


import org.example.ovr.Entity.Bill;
import org.example.ovr.Exception.ApiResponse;
import org.example.ovr.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/bills")
@CrossOrigin
public class BillController {

    @Autowired
    private BillService billService;


    @PostMapping("/add")
    public ApiResponse<Bill> createBill(@RequestBody Bill bill) {
        try {
            // Auto-calculate total if possible
            if (bill.getNumberOfDays() > 0 && bill.getRoomPrice() > 0) {
                bill.setTotalAmount(bill.getRoomPrice() * bill.getNumberOfDays());
            }

            // Set creation timestamp
            bill.setCreatedDate(LocalDateTime.now());

            // Save bill
            Bill savedBill = billService.saveBill(bill);

            // Generate PDF using new method
            Bill billWithPdf = billService.createPdfInvoice(savedBill);

            return new ApiResponse<>(200, "Bill created successfully", billWithPdf);

        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(400, "Error creating bill: " + e.getMessage(), null);
        }
    }


    @GetMapping("/all")
    public ApiResponse<List<Bill>> listAllBills() {
        try {
            List<Bill> bills = billService.listAllBills();
            return new ApiResponse<>(200, "Success", bills);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(400, "Error fetching bills: " + e.getMessage(), null);
        }
    }


    @GetMapping("/reservation/{reservationId}")
    public ApiResponse<List<Bill>> getBillsForReservation(@PathVariable Long reservationId) {
        try {
            List<Bill> bills = billService.findBillsByReservation(reservationId);
            if (bills.isEmpty()) {
                return new ApiResponse<>(404, "No bills found for this reservation", null);
            }
            return new ApiResponse<>(200, "Success", bills);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(400, "Error fetching bills: " + e.getMessage(), null);
        }
    }


}