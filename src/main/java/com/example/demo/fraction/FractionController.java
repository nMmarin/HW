package com.example.demo.fraction;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/fractions")
public class FractionController {

    private final FractionService service;

    public FractionController(FractionService service) {
        this.service = service;
    }

    @GetMapping("/proper")
    public boolean proper(@RequestParam int numerator, @RequestParam int denominator) {
        return service.isProper(new Fraction(numerator, denominator));
    }
}
