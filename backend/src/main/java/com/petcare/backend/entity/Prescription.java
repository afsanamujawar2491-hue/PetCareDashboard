package com.petcare.backend.entity;
import jakarta.persistence.*;
@Entity @Table(name="prescriptions") public class Prescription {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="owner_id",nullable=false) @com.fasterxml.jackson.annotation.JsonIgnore private User owner;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="pet_id",nullable=false) private Pet pet;
 private String medicine;
 private String dosage;
 private String instructions;
 private String veterinarian;
 private String prescribedDate;
 private String endDate;
 private String status;
 public Long getId(){return id;} public void setId(Long v){id=v;} public User getOwner(){return owner;} public void setOwner(User v){owner=v;} public Pet getPet(){return pet;} public void setPet(Pet v){pet=v;}
 public String getMedicine(){return medicine;} public void setMedicine(String v){medicine=v;}
 public String getDosage(){return dosage;} public void setDosage(String v){dosage=v;}
 public String getInstructions(){return instructions;} public void setInstructions(String v){instructions=v;}
 public String getVeterinarian(){return veterinarian;} public void setVeterinarian(String v){veterinarian=v;}
 public String getPrescribedDate(){return prescribedDate;} public void setPrescribedDate(String v){prescribedDate=v;}
 public String getEndDate(){return endDate;} public void setEndDate(String v){endDate=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
}
