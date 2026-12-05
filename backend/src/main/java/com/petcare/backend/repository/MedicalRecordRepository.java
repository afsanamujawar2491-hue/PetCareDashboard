package com.petcare.backend.repository;
import java.util.*; import org.springframework.data.jpa.repository.JpaRepository; import com.petcare.backend.entity.MedicalRecord;
public interface MedicalRecordRepository extends JpaRepository<MedicalRecord,Long>{ List<MedicalRecord> findByOwner_EmailOrderByIdDesc(String email); Optional<MedicalRecord> findByIdAndOwner_Email(Long id,String email); void deleteByPet_IdAndOwner_Email(Long petId,String email); }
