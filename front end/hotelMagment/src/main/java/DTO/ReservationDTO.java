/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */



package DTO;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDateTime;


public class ReservationDTO {

    private Long id;

    @JsonProperty("customerName")
    private String customerName;

    @JsonProperty("idType")
    private String idType;

    @JsonProperty("idNumber")
    private String idNumber;

    private String gender;
    private String country;

    // Use Integer so nulls are preserved
    @JsonProperty("roomNumber")
    private Integer roomNumber;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime checkIn;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime checkOut;

    private String phoneNumber;

    // Optional: Bill PDF URL if backend sends it
    private String billPdfUrl;



    public ReservationDTO() {}

    public ReservationDTO(String idType, String idNumber, String customerName, String gender,
                          String country, Integer roomNumber, LocalDateTime checkIn,
                          LocalDateTime checkOut, String phoneNumber) {
        this.idType = idType;
        this.idNumber = idNumber;
        this.customerName = customerName;
        this.gender = gender;
        this.country = country;
        this.roomNumber = roomNumber;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.phoneNumber = phoneNumber;
      
    }

    // ===== Getters & Setters =====
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getIdType() { return idType; }
    public void setIdType(String idType) { this.idType = idType; }

    public String getIdNumber() { return idNumber; }
    public void setIdNumber(String idNumber) { this.idNumber = idNumber; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public Integer getRoomNumber() { return roomNumber; }
    public void setRoomNumber(Integer roomNumber) { this.roomNumber = roomNumber; }

    public LocalDateTime getCheckIn() { return checkIn; }
    public void setCheckIn(LocalDateTime checkIn) { this.checkIn = checkIn; }

    public LocalDateTime getCheckOut() { return checkOut; }
    public void setCheckOut(LocalDateTime checkOut) { this.checkOut = checkOut; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getBillPdfUrl() { return billPdfUrl; }
    public void setBillPdfUrl(String billPdfUrl) { this.billPdfUrl = billPdfUrl; }


    @Override
    public String toString() {
        return "ReservationDTO{" +
                "id=" + id +
                ", customerName='" + customerName + '\'' +
                ", idType='" + idType + '\'' +
                ", idNumber='" + idNumber + '\'' +
                ", gender='" + gender + '\'' +
                ", country='" + country + '\'' +
                ", roomNumber=" + roomNumber +
                ", checkIn=" + checkIn +
                ", checkOut=" + checkOut +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", billPdfUrl='" + billPdfUrl + '\'' +
                '}';
    }
}