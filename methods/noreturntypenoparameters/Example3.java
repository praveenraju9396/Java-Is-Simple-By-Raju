package com.basics.methods.noreturntypenoparameters;

public class Example3 {

    void method1(){
        System.out.println("hi");
    }
    void method2(){
        System.out.println("hello");
    }
    public static void method3(){
        System.out.println("namasthey");
    }

    static void main() {
        System.out.println("main method started");
        Example3 obj = new Example3();      // (Q) can i create object only here
        obj.method1();
        obj.method2();            // instance method can call with help of object
        method3();               // static method can call directly (or)
        Example3.method3();      // static method can call with help of a class name
        System.out.println("main method ended");
    }

}
