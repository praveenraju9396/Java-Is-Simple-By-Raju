package com.basics.methods.noreturntypewithparameters;
//write a calculator program based on without return type and with parameters

public class Example2 {
    void addition(int a,int b){
        System.out.println("addition method called");
        System.out.println("sum of two numbers is:"+(a+b));

    }
    void subtraction(int a, int b){
        System.out.println("subtraction method called ");
        System.out.println("subtraction of two numbers is:"+(a-b));

    }
    void multiplication(int a, int b){
        System.out.println("multiplication method called ");
        System.out.println("multiplication of two numbers is:"+(a*b));

    }
    void division(int a, int b){
        System.out.println("division method called");
        System.out.println("division of two numbers is:"+(a/b));

    }
    void moduloDiv(int a, int b){
        System.out.println("modulo divison called ");
        System.out.println("modulo divison of two numbers is:"+(a%b));

    }
    public static void main(String[] args){
        System.out.println("main method started");
        Example2 obj = new Example2();
        obj.addition(2,3);
        obj.subtraction(5,3);
        obj.multiplication(2,4);
        obj.division(10,2);
        obj.moduloDiv(10,2);
        System.out.println("main method ended");
    }
}
