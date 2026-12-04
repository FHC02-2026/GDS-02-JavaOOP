package fraction;

public class FractionDemoApp {
    public static void main() {
        Fraction bruch1 = new Fraction(3, 4);

        bruch1.print();
        System.out.println("bruch1.toDecimal() = " + bruch1.toDecimal());


        Fraction b2 = new Fraction(1, 2);

        Fraction b3 = bruch1.multiplicate(b2);
        b3.print();
        System.out.println("b3.toDecimal() = " + b3.toDecimal());
    }
}
