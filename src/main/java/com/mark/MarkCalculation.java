package com.mark;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MarkCalculation {

    Markconverter converter = new Markconverter();

    // Maths Mark
    @GetMapping("/Maths")
    public String mathsMark(@RequestParam double mark) {

        double maths = converter.maths(mark);

        return "Maths mark = " + maths;
    }

    // Chemistry Mark
    @GetMapping("/Chemistry")
    public String chemistryMark(@RequestParam double mark) {

        double chemistry = converter.chemistry(mark);

        return "Chemistry mark = " + chemistry;
    }
}