package com.petcare.backend.repository;
import java.util.*; import org.springframework.data.jpa.repository.JpaRepository; import com.petcare.backend.entity.Prescription;
public interface PrescriptionRepository extends JpaRepository<Prescription,Long>{ List<Prescription> findByOwner_EmailOrderByIdDesc(String email); Optional<Prescription> findByIdAndOwner_Email(Long id,String email); void deleteByPet_IdAndOwner_Email(Long petId,String email); }
