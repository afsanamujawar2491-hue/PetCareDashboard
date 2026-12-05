package com.petcare.backend.entity;
import jakarta.persistence.*;
@Entity @Table(name="pets") public class Pet {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="owner_id",nullable=false) @com.fasterxml.jackson.annotation.JsonIgnore private User owner;
 private String name; private String species; private String breed; private String birthDate; private String sex; private String weight; private String notes;
 public Long getId(){return id;} public void setId(Long v){id=v;} public User getOwner(){return owner;} public void setOwner(User v){owner=v;}
 public String getName(){return name;} public void setName(String v){name=v;} public String getSpecies(){return species;} public void setSpecies(String v){species=v;} public String getBreed(){return breed;} public void setBreed(String v){breed=v;} public String getBirthDate(){return birthDate;} public void setBirthDate(String v){birthDate=v;} public String getSex(){return sex;} public void setSex(String v){sex=v;} public String getWeight(){return weight;} public void setWeight(String v){weight=v;} public String getNotes(){return notes;} public void setNotes(String v){notes=v;}
}
