package com.example.jpanplus1optimization.city;

import com.example.jpanplus1optimization.city.model.CityEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CityRepository extends JpaRepository<CityEntity, Long>  {

    Optional<CityEntity> findByCity(String city);

}
