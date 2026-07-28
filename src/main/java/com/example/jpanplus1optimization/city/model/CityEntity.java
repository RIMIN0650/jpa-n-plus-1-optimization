package com.example.jpanplus1optimization.city.model;

import com.example.jpanplus1optimization.country.model.CountryEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class CityEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String city;

    @ManyToOne(fetch = FetchType.LAZY)
    private CountryEntity countryEntity;

}
