package by.bogdanov.JUnit.model;

public class Calculator {

    private int a;
    private int b;

    public int add (int a, int b){
        return a + b;
    }

    public int substruct(int a, int b){
        return a - b;
    }

    public int dividedResult(int a, int b){
        return a / b;
    }

    public int multipliedResult (int a, int b){
        return a * b;
    }

    public boolean isPositive(int a){
        return a > 0;
    }

    public boolean isOdd(int a){
        return a % 2 != 0;
    }

    public int power(int a, int b){
        return (int) Math.pow(a,b);
    }
}
