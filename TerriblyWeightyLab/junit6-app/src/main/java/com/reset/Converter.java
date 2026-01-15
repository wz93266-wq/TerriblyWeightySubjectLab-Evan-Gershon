package com.reset;

public class Converter {
    public String OuncesToPounds(int ounces) {
        double lbs = ounces / 16.0000;
        
        return lbs + " lbs";
    }

    public String OuncesToPoundsAndOunces(int ounces) {
        int lbs = ounces / 16;
        int remaining_ounces = ounces % 16;

        return lbs + " lbs " + remaining_ounces + " oz";
    }
}