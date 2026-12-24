package com.example.passwordgen;

public class Main {

    public static void main(String[] args) {
        int length = 12;
        boolean useUppercase = true;
        boolean useDigits = true;
        boolean useSymbols = false;

        for (String arg : args) {
            switch (arg) {
                case "--no-uppercase": useUppercase = false; break;
                case "--no-digits": useDigits = false; break;
                case "--symbols": useSymbols = true; break;
                default:
                    if (arg.startsWith("--length=")) {
                        length = Integer.parseInt(arg.substring(9));
                    }
            }
        }

        PasswordGenerator generator = new PasswordGenerator();
        System.out.println(generator.generate(length, useUppercase, useDigits, useSymbols));
    }
}
