package com.basics.methods.noreturntypenoparameters;

public class Example1 {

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
        method3();
        System.out.println("mainmmethod ended");
    }
}

//here the output be like
//main method started
//namasthey
//main method ended because of a static method can call directly in a static method
