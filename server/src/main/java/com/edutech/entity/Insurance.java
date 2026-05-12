package com.edutech.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.persistence.*;
import javax.validation.constraints.*;
import java.time.LocalDate;

@Entity
public class Insurance {

     // Add the required code here!
     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long insuranceId;

     @NotBlank
     private String providerName;

     @NotBlank
     @Column(unique = true)
     private String policyNumber;

     @NotNull
     private LocalDate starDate;

     @NotNull
     private LocalDate endDate;

     @DecimalMin(value = "0.0", inclusive = false)
     private double premiumAmout;

     @NotBlank
     private String coverageType;

     @OneToOne(fetch = FetchType.EAGER)
     @JoinColumn(name = "vehicle_id", nullable = false)
     Vehicle vehicle;

     public Insurance() {
     }

     public Insurance(Long insuranceId, @NotBlank String providerName, @NotBlank String policyNumber,
               @NotNull LocalDate starDate, @NotNull LocalDate endDate,
               @DecimalMin(value = "0.0", inclusive = false) double premiumAmout, @NotBlank String coverageType,
               Vehicle vehicle) {
          this.insuranceId = insuranceId;
          this.providerName = providerName;
          this.policyNumber = policyNumber;
          this.starDate = starDate;
          this.endDate = endDate;
          this.premiumAmout = premiumAmout;
          this.coverageType = coverageType;
          this.vehicle = vehicle;
     }

     public String getProviderName() {
          return providerName;
     }

     public void setProviderName(String providerName) {
          this.providerName = providerName;
     }

     public String getPolicyNumber() {
          return policyNumber;
     }

     public void setPolicyNumber(String policyNumber) {
          this.policyNumber = policyNumber;
     }

     public LocalDate getStarDate() {
          return starDate;
     }

     public void setStarDate(LocalDate starDate) {
          this.starDate = starDate;
     }

     public LocalDate getEndDate() {
          return endDate;
     }

     public void setEndDate(LocalDate endDate) {
          this.endDate = endDate;
     }

     public double getPremiumAmout() {
          return premiumAmout;
     }

     public void setPremiumAmout(double premiumAmout) {
          this.premiumAmout = premiumAmout;
     }

     public String getCoverageType() {
          return coverageType;
     }

     public void setCoverageType(String coverageType) {
          this.coverageType = coverageType;
     }

     public Vehicle getVehicle() {
          return vehicle;
     }

     public void setVehicle(Vehicle vehicle) {
          this.vehicle = vehicle;
     }

     @Override
     public String toString() {
          return "Insurance [insuranceId=" + insuranceId + ", providerName=" + providerName + ", policyNumber="
                    + policyNumber + ", starDate=" + starDate + ", endDate=" + endDate + ", premiumAmout="
                    + premiumAmout + ", coverageType=" + coverageType + ", vehicle=" + vehicle + "]";
     }

     public Long getInsuranceId() {
          return insuranceId;
     }

     public void setInsuranceId(Long insuranceId) {
          this.insuranceId = insuranceId;
     }

}
