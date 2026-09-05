package Polymorphism;

class Calculator {
    int calculate(int a, int b) {
        return a + b;
    }

    int calculate(int a, int b, int c) {
        return a+b+c;
    }
    double calculate(double a , double b){
        return a+b;
    }
}

public class threeoverloadmethods {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        System.out.println(calculator.calculate(1 , 2));
        System.out.println(calculator.calculate(1.0,2));
        System.out.println(calculator.calculate(1,2,3));
    }
}
