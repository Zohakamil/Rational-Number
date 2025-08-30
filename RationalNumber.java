public class RationalNumber {
    private int numerator, denominator;

    public RationalNumber(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Denominator cannot be zero");
        }
        this.numerator = numerator;
        this.denominator = denominator;

        simplfy();
    }

    private void simplfy(){
        int gcd1 = gcd(Math.abs(numerator), Math.abs(denominator));
        numerator /= gcd1;
        denominator /= gcd1;

      
        if (denominator < 0) {
            numerator = -numerator;
            denominator = -denominator;
        }
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public int getNumerator() {
        return numerator;
    }
    public int getDenominator() {
        return denominator;
    }

    public RationalNumber add(RationalNumber other){
        int newNum=this.numerator*other.denominator+this.denominator*other.numerator;
        int newDenom=this.denominator*other.denominator;
        return new RationalNumber(newNum, newDenom);
    }

    public RationalNumber subtract(RationalNumber other){
        int newNum= this.numerator*other.denominator-this.denominator*other.numerator;
        int newDenom=this.denominator*other.denominator;
        return new RationalNumber(newNum, newDenom);
    }

    public RationalNumber multiply(RationalNumber other){
        int newNum=this.numerator*other.numerator;
        int newDenom=this.denominator*other.denominator;
        return new RationalNumber(newNum, newDenom);
    }

    public RationalNumber divide(RationalNumber other){
        int newNum=this.numerator*other.denominator;
        int newDenom=this.denominator*other.denominator;
        return new RationalNumber(newNum, newDenom);
    }

    @Override
    public String toString() {
        if (denominator == 1) {
            return String.valueOf(numerator);
        }
        return numerator + "/" + denominator;
    }
}

