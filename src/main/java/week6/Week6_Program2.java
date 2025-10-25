package week6;
class Calculator {

    // 2-parameter add
    int add(int a, int b) {
        return a + b;
    }

    // 3-parameter add
    int add(int a, int b, int c) {
        return a + b + c;
    }

    // add using double
    double add(double a, double b) {
        return a + b;
    }
}

public class Week6_Program2 {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println("add(2, 3) = " + calc.add(2, 3));
        System.out.println("add(1, 2, 3) = " + calc.add(1, 2, 3));
        System.out.println("add(2.5, 3.7) = " + calc.add(2.5, 3.7));
    }
}
