package com.example.demo.fraction;

public class Fraction {
    private int numerator;
    private int denominator;

    public Fraction() {}

    public Fraction(int numerator, int denominator) {
        if (denominator == 0) throw new IllegalArgumentException("Denominator cannot be zero");
        this.numerator = numerator;
        this.denominator = denominator;
    }

    public int getNumerator() { return numerator; }
    public void setNumerator(int numerator) { this.numerator = numerator; }

    public int getDenominator() { return denominator; }
    public void setDenominator(int denominator) { this.denominator = denominator; }
}
