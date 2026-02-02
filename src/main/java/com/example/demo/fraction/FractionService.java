package com.example.demo.fraction;

import org.springframework.stereotype.Service;

@Service
public class FractionService {

    public boolean isProper(Fraction f) {
        return Math.abs(f.getNumerator()) < Math.abs(f.getDenominator());
    }

    public Fraction reduce(Fraction f) {
        int g = gcd(Math.abs(f.getNumerator()), Math.abs(f.getDenominator()));
        return new Fraction(f.getNumerator() / g, f.getDenominator() / g);
    }

    public Fraction add(Fraction a, Fraction b) {
        return reduce(new Fraction(
                a.getNumerator() * b.getDenominator() + b.getNumerator() * a.getDenominator(),
                a.getDenominator() * b.getDenominator()
        ));
    }

    public Fraction subtract(Fraction a, Fraction b) {
        return reduce(new Fraction(
                a.getNumerator() * b.getDenominator() - b.getNumerator() * a.getDenominator(),
                a.getDenominator() * b.getDenominator()
        ));
    }

    public Fraction multiply(Fraction a, Fraction b) {
        return reduce(new Fraction(
                a.getNumerator() * b.getNumerator(),
                a.getDenominator() * b.getDenominator()
        ));
    }

    public Fraction divide(Fraction a, Fraction b) {
        return reduce(new Fraction(
                a.getNumerator() * b.getDenominator(),
                a.getDenominator() * b.getNumerator()
        ));
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int t = b;
            b = a % b;
            a = t;
        }
        return a;
    }
}
