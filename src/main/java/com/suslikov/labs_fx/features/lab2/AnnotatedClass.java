package com.suslikov.labs_fx.features.lab2;

import com.suslikov.labs_fx.core.ResultPrinter;

public class AnnotatedClass {
    private ResultPrinter resultPrinter;

    public void setResultPrinter(ResultPrinter resultPrinter) {
        this.resultPrinter = resultPrinter;
    }

    private void print(String message) {
        if (resultPrinter != null) {
            resultPrinter.println(message);
        } else {
            System.out.println(message); // fallback to console
        }
    }

    // Публичные методы
    public void publicMethod1(String text) {
        print("Public method 1 called with: " + text);
    }

    public int publicMethod2(int a, int b) {
        int result = a + b;
        print("Public method 2: " + a + " + " + b + " = " + result);
        return result;
    }

    // Защищенные методы
    @RepeatableMethod(3)
    protected void protectedMethod1(String name, int age) {
        print("Protected method 1: " + name + ", age: " + age);
    }

    @RepeatableMethod(2)
    protected double protectedMethod2(double x, double y) {
        double result = x * y;
        print("Protected method 2: " + x + " * " + y + " = " + result);
        return result;
    }

    // Приватные методы
    @RepeatableMethod(4)
    private void privateMethod1() {
        print("Private method 1 called (no parameters)");
    }

    @RepeatableMethod(1)
    private String privateMethod2(String a, String b, String c) {
        String result = a + " " + b + " " + c;
        print("Private method 2: " + result);
        return result;
    }

    // Еще один приватный метод без аннотации
    private void privateMethod3() {
        print("This method won't be called");
    }
}