package com.petcare.backend.repository;
import java.util.*; import org.springframework.data.jpa.repository.JpaRepository; import com.petcare.backend.entity.Pet;
public interface PetRepository extends JpaRepository<Pet,Long>{ List<Pet> findByOwner_EmailOrderByIdDesc(String email); Optional<Pet> findByIdAndOwner_Email(Long id,String email); }
