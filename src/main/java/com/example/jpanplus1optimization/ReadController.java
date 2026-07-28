package com.example.jpanplus1optimization;

import com.example.jpanplus1optimization.country.CountryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@RequiredArgsConstructor
public class ReadController {

    private final CountryService countryService;

    @GetMapping("/read/one/parent")
    public String readOneParent(Model model) {

        model.addAttribute("COUNTRYLIST", countryService.readCountry());

        return "readOneParent";
    }

    @GetMapping("/read/one/child")
    public String readOneChild(Model model) {

        model.addAttribute("COUNTRYLIST", countryService.readCountryFetch());

        return "readOneChild";
    }

    @GetMapping("/read/many/child/{cityname}")
    public String readManyChild(Model model, @PathVariable("cityname") String cityname) {

        model.addAttribute("CITY", countryService.readCity(cityname));

        return "readManyChild";
    }
}
