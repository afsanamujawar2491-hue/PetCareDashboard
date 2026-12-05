package com.petcare.backend.entity;
import jakarta.persistence.*;
@Entity @Table(name="appointments") public class Appointment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="owner_id",nullable=false) @com.fasterxml.jackson.annotation.JsonIgnore private User owner;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="pet_id",nullable=false) private Pet pet;
 private String appointmentDate;
 private String appointmentTime;
 private String reason;
 private String veterinarian;
 private String clinic;
 private String status;
 private String notes;
 public Long getId(){return id;} public void setId(Long v){id=v;} public User getOwner(){return owner;} public void setOwner(User v){owner=v;} public Pet getPet(){return pet;} public void setPet(Pet v){pet=v;}
 public String getAppointmentDate(){return appointmentDate;} public void setAppointmentDate(String v){appointmentDate=v;}
 public String getAppointmentTime(){return appointmentTime;} public void setAppointmentTime(String v){appointmentTime=v;}
 public String getReason(){return reason;} public void setReason(String v){reason=v;}
 public String getVeterinarian(){return veterinarian;} public void setVeterinarian(String v){veterinarian=v;}
 public String getClinic(){return clinic;} public void setClinic(String v){clinic=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
 public String getNotes(){return notes;} public void setNotes(String v){notes=v;}
}
