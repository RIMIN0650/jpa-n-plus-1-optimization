package com.example.jpanplus1optimization.country;

import com.example.jpanplus1optimization.country.model.CountryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CountryRepository extends JpaRepository<CountryEntity, Long> {

    Optional<CountryEntity> findByCountry(String Country);

}
