package com.example.jpanplus1optimization.country;

import com.example.jpanplus1optimization.city.CityRepository;
import com.example.jpanplus1optimization.city.model.CityEntity;
import com.example.jpanplus1optimization.country.model.CountryEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CountryService {

    private final CountryRepository countryRepository;
    private final CityRepository cityRepository;

    // 국가 추가
    public void createCountry(String countryName) {
        CountryEntity countryEntity = new CountryEntity();
        countryEntity.setCountry(countryName);

        countryRepository.save(countryEntity);
    }

    // 도시 추가 (국가 연관)
    public void createCity(String countryName, String cityName) {

        CityEntity cityEntity = new CityEntity();
        cityEntity.setCity(cityName);
        cityRepository.save(cityEntity);

        CountryEntity countryEntity = countryRepository.findByCountry(countryName).orElseThrow();
        countryEntity.addCityEntity(cityEntity);

        countryRepository.save(countryEntity);

    }

    public List<CountryEntity> readCountry() {
        return countryRepository.findAll();
    }

    public List<CountryEntity> readCountryFetch() {
        return countryRepository.findAllFetch();
    }


    public CityEntity readCity(String cityName) {
        return cityRepository.findByCity(cityName).orElseThrow();
    }


}
