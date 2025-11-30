package lab9.soft.controllers;

import lab9.soft.services.CountryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CountryController {

    private final CountryService countryService;

    public CountryController(CountryService countryService) {
        this.countryService = countryService;
    }

    @GetMapping("/countries")
    public String countriesPage(Model model) {
        model.addAttribute("countries", countryService.getAllCountries());
        return "countries";
    }
}
