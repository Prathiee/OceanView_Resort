package org.example.ovr.service;


import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import org.example.ovr.Entity.Bill;
import org.example.ovr.repository.BillRepository;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.format.DateTimeFormatter;
import java.util.List;
@Service
public class BillService {

    private final BillRepository billRepository;
    private static final String PDF_FOLDER = "generated_bills/";
    private static final String PDF_BASE_URL = "http://localhost:8080/bills/";

    public BillService(BillRepository billRepository) {
        this.billRepository = billRepository;
    }

    // Save or update a bill
    public Bill saveBill(Bill bill) {
        return billRepository.save(bill);
    }

    // Retrieve all bills
    public List<Bill> listAllBills() {
        return billRepository.findAll();
    }

    // Retrieve bills for a specific reservation
    public List<Bill> findBillsByReservation(Long reservationId) {
        return billRepository.findByReservationId(reservationId);
    }

    // Remove a bill
    public void removeBill(Long id) {
        billRepository.deleteById(id);
    }

    // Generate a PDF invoice for the bill
    public Bill createPdfInvoice(Bill bill) {
        try {
            File folder = new File(PDF_FOLDER);
            if (!folder.exists()) folder.mkdirs();

            String fileName = "Invoice_" + bill.getId() + ".pdf";
            String fullPath = PDF_FOLDER + fileName;

            PdfWriter writer = new PdfWriter(fullPath);
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);

            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd MMM yyyy HH:mm");

            // ===== HEADER =====
            document.add(new Paragraph("~~~ INVOICE OF OCEAN VIEW RESORT ~~~")
                    .setBold().setFontSize(22).setTextAlignment(TextAlignment.CENTER));
            document.add(new Paragraph("Guest Invoice").setBold().setFontSize(18).setTextAlignment(TextAlignment.CENTER));
            document.add(new Paragraph("\n"));

            // ===== RESERVATION INFO =====
            Table infoTable = new Table(UnitValue.createPercentArray(new float[]{3, 3})).useAllAvailableWidth();
            infoTable.addCell(new Cell().add(new Paragraph("Invoice #:").setBold()));
            infoTable.addCell(new Cell().add(new Paragraph("INV-" + bill.getId())));
            infoTable.addCell(new Cell().add(new Paragraph("Reservation #:").setBold()));
            infoTable.addCell(new Cell().add(new Paragraph(String.valueOf(bill.getReservationId()))));
            infoTable.addCell(new Cell().add(new Paragraph("Room #:").setBold()));
            infoTable.addCell(new Cell().add(new Paragraph(String.valueOf(bill.getRoomNumber()))));
            infoTable.addCell(new Cell().add(new Paragraph("Check-In:").setBold()));
            infoTable.addCell(new Cell().add(new Paragraph(bill.getCreatedDate().format(dtf))));
            infoTable.addCell(new Cell().add(new Paragraph("Check-Out:").setBold()));
            infoTable.addCell(new Cell().add(new Paragraph(bill.getCreatedDate().plusDays(bill.getNumberOfDays()).format(dtf))));
            infoTable.addCell(new Cell().add(new Paragraph("Nights:").setBold()));
            infoTable.addCell(new Cell().add(new Paragraph(String.valueOf(bill.getNumberOfDays()))));
            document.add(infoTable);
            document.add(new Paragraph("\n"));

            // ===== CHARGES =====
            Table charges = new Table(UnitValue.createPercentArray(new float[]{4,1,2,2})).useAllAvailableWidth();
            charges.addHeaderCell(new Cell().add(new Paragraph("Description").setBold()));
            charges.addHeaderCell(new Cell().add(new Paragraph("Days").setBold()));
            charges.addHeaderCell(new Cell().add(new Paragraph("Rate").setBold()));
            charges.addHeaderCell(new Cell().add(new Paragraph("Total").setBold()));

            double roomTotal = bill.getRoomPrice() * bill.getNumberOfDays();
            charges.addCell("Room Stay");
            charges.addCell(String.valueOf(bill.getNumberOfDays()));
            charges.addCell(String.format("%.2f", bill.getRoomPrice()));
            charges.addCell(String.format("%.2f", roomTotal));

            document.add(charges);
            document.add(new Paragraph("\n"));

            // ===== SUMMARY =====
            double serviceFee = roomTotal * 0.05;
            double taxes = roomTotal * 0.12;
            double grandTotal = roomTotal + serviceFee + taxes;

            Table summary = new Table(UnitValue.createPercentArray(new float[]{3,1})).useAllAvailableWidth();
            summary.addCell(new Cell().add(new Paragraph("Subtotal").setBold()));
            summary.addCell(new Cell().add(new Paragraph(String.format("%.2f", roomTotal))));
            summary.addCell(new Cell().add(new Paragraph("Service Fee (5%)").setBold()));
            summary.addCell(new Cell().add(new Paragraph(String.format("%.2f", serviceFee))));
            summary.addCell(new Cell().add(new Paragraph("Taxes (12%)").setBold()));
            summary.addCell(new Cell().add(new Paragraph(String.format("%.2f", taxes))));
            summary.addCell(new Cell().add(new Paragraph("TOTAL").setBold().setFontSize(14)));
            summary.addCell(new Cell().add(new Paragraph(String.format("%.2f", grandTotal)).setBold().setFontSize(14)));
            document.add(summary);
            document.add(new Paragraph("\n"));

            // ===== FOOTER =====
            document.add(new Paragraph("------------------------------------------------------").setTextAlignment(TextAlignment.CENTER));
            document.add(new Paragraph("Thank you for choosing Sunset Haven Resort!")
                    .setTextAlignment(TextAlignment.CENTER).setItalic());
            document.add(new Paragraph("------------------------------------------------------").setTextAlignment(TextAlignment.CENTER));

            document.close();

            // Save PDF path and URL
            bill.setPdfPath(fullPath);
            bill.setPdfUrl(PDF_BASE_URL + fileName);

            return billRepository.save(bill);

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to generate PDF invoice: " + e.getMessage());
        }
    }
}