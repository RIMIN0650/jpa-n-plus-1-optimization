package com.example.jpanplus1optimization.country;

import com.example.jpanplus1optimization.country.model.CountryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface CountryRepository extends JpaRepository<CountryEntity, Long> {

    Optional<CountryEntity> findByCountry(String Country);

    @Query("SELECT co FROM CountryEntity co " +
            "LEFT JOIN FETCH co.cityEntities ci")
    List<CountryEntity> findAllFetch();

}
