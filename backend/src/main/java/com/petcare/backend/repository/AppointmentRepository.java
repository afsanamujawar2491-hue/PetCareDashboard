package com.petcare.backend.repository;
import java.util.*; import org.springframework.data.jpa.repository.JpaRepository; import com.petcare.backend.entity.Appointment;
public interface AppointmentRepository extends JpaRepository<Appointment,Long>{ List<Appointment> findByOwner_EmailOrderByIdDesc(String email); Optional<Appointment> findByIdAndOwner_Email(Long id,String email); void deleteByPet_IdAndOwner_Email(Long petId,String email); }
