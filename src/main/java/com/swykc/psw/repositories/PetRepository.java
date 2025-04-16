package com.swykc.psw.repositories;

import com.swykc.psw.entity.Pet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PetRepository extends JpaRepository<Pet, Long>, JpaSpecificationExecutor<Pet> {

    Pet findByPetName(String petName);

    @Query("SELECT p.type.typeName, COUNT(p) FROM Pet p GROUP BY p.type")
    List<Object[]> countPetsByType();

    @Query(value = "SELECT * FROM psw_pet ORDER BY RAND() LIMIT :limit", nativeQuery = true)
    List<Pet> findRandomPets(int limit);
}
