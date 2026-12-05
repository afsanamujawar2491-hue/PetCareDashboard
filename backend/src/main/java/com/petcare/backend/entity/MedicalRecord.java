package com.petcare.backend.entity;
import jakarta.persistence.*;
@Entity @Table(name="medical_records") public class MedicalRecord {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="owner_id",nullable=false) @com.fasterxml.jackson.annotation.JsonIgnore private User owner;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="pet_id",nullable=false) private Pet pet;
 private String recordDate;
 private String category;
 private String title;
 private String details;
 private String veterinarian;
 public Long getId(){return id;} public void setId(Long v){id=v;} public User getOwner(){return owner;} public void setOwner(User v){owner=v;} public Pet getPet(){return pet;} public void setPet(Pet v){pet=v;}
 public String getRecordDate(){return recordDate;} public void setRecordDate(String v){recordDate=v;}
 public String getCategory(){return category;} public void setCategory(String v){category=v;}
 public String getTitle(){return title;} public void setTitle(String v){title=v;}
 public String getDetails(){return details;} public void setDetails(String v){details=v;}
 public String getVeterinarian(){return veterinarian;} public void setVeterinarian(String v){veterinarian=v;}
}
