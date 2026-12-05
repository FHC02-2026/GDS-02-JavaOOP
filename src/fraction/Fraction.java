package fraction;

public class Fraction {

    private int numerator; // Zähler
    private int denominator;  // Nenner

    public Fraction(int numerator, int denominator) {
        this.numerator = numerator;
        this.denominator = denominator;
    }

    public void print(){
        System.out.println(numerator + " / " + denominator);
    }

    public double toDecimal() {
        return numerator / (denominator * 1.0);
       // return numerator / (double) denominator;
    }

    public Fraction multiplicate(Fraction b2){
        int new_numerator = this.numerator * b2.numerator;
        int new_denominator = denominator * b2.denominator;

        Fraction newFraction = new Fraction(new_numerator, new_denominator);
        return newFraction;
    }

    public Fraction multiplicate2(Fraction b2){
        Fraction newFraction = new Fraction(this.numerator * b2.numerator, denominator * b2.denominator);
        return newFraction;
    }

    public Fraction multiplicate(Fraction b2, Fraction b3) {
        int new_numerator = this.numerator * b2.numerator * b3.numerator;
        int new_denominator = denominator * b2.denominator * b3.denominator;

        Fraction newFraction = new Fraction(new_numerator, new_denominator);
        return newFraction;
        //return multiplicate(b2).multiplicate(b3);
    }


}
