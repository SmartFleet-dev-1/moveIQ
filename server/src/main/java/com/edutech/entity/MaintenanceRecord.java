package com.edutech.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.persistence.*;
import javax.validation.constraints.*;
import java.time.LocalDate;

@Entity
public class MaintenanceRecord {

     // Add the required code here!
     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long maintainanceId;

     @NotNull
     @PastOrPresent
     private LocalDate serivceDate;

     @NotBlank
     private String serviceType;

     @NotBlank
     private String serviceCenter;

     @DecimalMin(value = "0.0", inclusive = false)
     private double serviceCost;

     private LocalDate nextServiceDate; // optional

     private String remarks;

     @ManyToOne(fetch = FetchType.EAGER)
     @JoinColumn(name = "vehicle_id", nullable = false)
     private Vehicle vehicle;

     public MaintenanceRecord() {
     }

     public MaintenanceRecord(Long maintainanceId, @NotNull @PastOrPresent LocalDate serivceDate,
               @NotBlank String serviceType, @NotBlank String serviceCenter,
               @DecimalMin(value = "0.0", inclusive = false) double serviceCost, LocalDate nextServiceDate,
               String remarks,
               Vehicle vehicle) {
          this.maintainanceId = maintainanceId;
          this.serivceDate = serivceDate;
          this.serviceType = serviceType;
          this.serviceCenter = serviceCenter;
          this.serviceCost = serviceCost;
          this.nextServiceDate = nextServiceDate;
          this.remarks = remarks;
          this.vehicle = vehicle;
     }

     public MaintenanceRecord(@NotNull @PastOrPresent LocalDate serivceDate, @NotBlank String serviceType,
               @NotBlank String serviceCenter, @DecimalMin(value = "0.0", inclusive = false) double serviceCost,
               LocalDate nextServiceDate, String remarks, Vehicle vehicle) {
          this.serivceDate = serivceDate;
          this.serviceType = serviceType;
          this.serviceCenter = serviceCenter;
          this.serviceCost = serviceCost;
          this.nextServiceDate = nextServiceDate;
          this.remarks = remarks;
          this.vehicle = vehicle;
     }

     public Long getMaintainanceId() {
          return maintainanceId;
     }

     public void setMaintainanceId(Long maintainanceId) {
          this.maintainanceId = maintainanceId;
     }

     public LocalDate getSerivceDate() {
          return serivceDate;
     }

     public void setSerivceDate(LocalDate serivceDate) {
          this.serivceDate = serivceDate;
     }

     public String getServiceType() {
          return serviceType;
     }

     public void setServiceType(String serviceType) {
          this.serviceType = serviceType;
     }

     public String getServiceCenter() {
          return serviceCenter;
     }

     public void setServiceCenter(String serviceCenter) {
          this.serviceCenter = serviceCenter;
     }

     public double getServiceCost() {
          return serviceCost;
     }

     public void setServiceCost(double serviceCost) {
          this.serviceCost = serviceCost;
     }

     public LocalDate getNextServiceDate() {
          return nextServiceDate;
     }

     public void setNextServiceDate(LocalDate nextServiceDate) {
          this.nextServiceDate = nextServiceDate;
     }

     public String getRemarks() {
          return remarks;
     }

     public void setRemarks(String remarks) {
          this.remarks = remarks;
     }

     public Vehicle getVehicle() {
          return vehicle;
     }

     public void setVehicle(Vehicle vehicle) {
          this.vehicle = vehicle;
     }

     @Override
     public String toString() {
          return "MaintenanceRecord [maintainanceId=" + maintainanceId + ", serivceDate=" + serivceDate
                    + ", serviceType=" + serviceType + ", serviceCenter=" + serviceCenter + ", serviceCost="
                    + serviceCost + ", nextServiceDate=" + nextServiceDate + ", remarks=" + remarks + ", vehicle="
                    + vehicle + "]";
     }

}
