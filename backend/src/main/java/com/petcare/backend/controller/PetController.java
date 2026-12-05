package com.petcare.backend.controller;
import java.util.*; import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import org.springframework.security.core.Authentication;
import com.petcare.backend.entity.*; import com.petcare.backend.repository.*;
@RestController @RequestMapping("/api/pets") public class PetController {
 private final PetRepository repo; private final UserRepository users; private final AppointmentRepository appointments; private final PrescriptionRepository prescriptions; private final MedicalRecordRepository records;
 public PetController(PetRepository repo,UserRepository users,AppointmentRepository appointments,PrescriptionRepository prescriptions,MedicalRecordRepository records){this.repo=repo;this.users=users;this.appointments=appointments;this.prescriptions=prescriptions;this.records=records;}
 @GetMapping public List<Pet> all(Authentication a){return repo.findByOwner_EmailOrderByIdDesc(a.getName());}
 @PostMapping public ResponseEntity<?> create(@RequestBody Map<String,Object> m,Authentication a){Pet p=new Pet();p.setOwner(users.findByEmail(a.getName()).orElseThrow());apply(p,m);return ResponseEntity.status(201).body(repo.save(p));}
 @PutMapping("/{id}") public ResponseEntity<?> update(@PathVariable Long id,@RequestBody Map<String,Object> m,Authentication a){var p=repo.findByIdAndOwner_Email(id,a.getName());if(p.isEmpty())return ResponseEntity.notFound().build();apply(p.get(),m);return ResponseEntity.ok(repo.save(p.get()));}
 private void apply(Pet p,Map<String,Object> m){if(m.containsKey("name"))p.setName(s(m,"name"));if(m.containsKey("species"))p.setSpecies(s(m,"species"));if(m.containsKey("breed"))p.setBreed(s(m,"breed"));if(m.containsKey("birthDate"))p.setBirthDate(s(m,"birthDate"));if(m.containsKey("sex"))p.setSex(s(m,"sex"));if(m.containsKey("weight"))p.setWeight(s(m,"weight"));if(m.containsKey("notes"))p.setNotes(s(m,"notes"));}
 private String s(Map<String,Object> m,String k){return m.get(k)==null?null:m.get(k).toString();}
 @DeleteMapping("/{id}") public ResponseEntity<?> delete(@PathVariable Long id,Authentication a){var p=repo.findByIdAndOwner_Email(id,a.getName());if(p.isEmpty())return ResponseEntity.notFound().build();appointments.deleteByPet_IdAndOwner_Email(id,a.getName());prescriptions.deleteByPet_IdAndOwner_Email(id,a.getName());records.deleteByPet_IdAndOwner_Email(id,a.getName());repo.delete(p.get());return ResponseEntity.noContent().build();}
}
