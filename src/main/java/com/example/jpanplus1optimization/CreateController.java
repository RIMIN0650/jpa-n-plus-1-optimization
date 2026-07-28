package com.example.jpanplus1optimization;

import com.example.jpanplus1optimization.country.CountryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class CreateController {

    private final CountryService countryService;

    @GetMapping("/country")
    public String countryPage() {

        return "country";
    }

    @GetMapping("/create/country")
    public String countryProcess(@RequestParam String country) {

        countryService.createCountry(country);

        return "redirect:/country";
    }

    @GetMapping("/create/city")
    public String cityProcess(@RequestParam String country, @RequestParam String city) {

        countryService.createCity(country, city);

        return "redirect:/country";
    }

}
