package com.basics.methods.noreturntypenoparameters;
//wap to calculate the values using methods
public class Example4 {
    void method1(){
        int a=10;
        int b=20;             // the scope of a variable inside a method is for that method only
        System.out.println(a+b);
    }
    void method2(){
        int a=20;
        int b=30;             // no problem for taking the same variables in diff methods
        System.out.println(a-b);
    }
    public static void method3(){
        int a=2;
        int b=3;
        System.out.println(a*b);
    }
    public static void method4(){
        int a=9;
        int b=3;
        System.out.println(a/b);
    }
    public static void main(String[] args){
        System.out.println("main method started");
        method3();
        Example4.method4();    // static method can call directly or with class name

        Example4 obj = new Example4();         // created an obj

        obj.method1();
        obj.method2();            // instance method can call with help of object

        System.out.println("main method ended");

    }

}

//note:- we cannot create a method without return type
