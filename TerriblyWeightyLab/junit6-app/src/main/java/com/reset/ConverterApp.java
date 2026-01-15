package com.reset;

/**
 * Hello world!
 */

public class ConverterApp {
    public static void main(String[] args) {
        Converter poundConverter = new Converter();

        System.out.println(poundConverter.OuncesToPounds(16));
        System.out.println(poundConverter.OuncesToPoundsAndOunces(25));
    }
}
