package com.basics.methods.noreturntypenoparameters;
//(Q) it is the only way for creating a object inside a main method?
//(A) no the object creation is possible in class level,method level(static or instance),constructor level,main method level,
public class Example5 {
    void method1(){
        Example5 obj1 = new Example5();    // creating an object inside an instance method this object scope is- this method only.
        obj1.method2();
        System.out.println("instance method1");
    }

    void method2(){

        System.out.println("instance method2");
    }

    void method3(){
        System.out.println("instance method3");
    }

    static void method4(){
        Example5 obj1 = new Example5();  // create an object in static method .scope of obj1 - this method only
        obj1.method3();
        System.out.println("static method 1 ");
    }

    static void main() {
        System.out.println("main method started");
        Example5.method4();   // static method call with help of class name or we can call directly

        //obj1.method1();   here we get compile time error because of the obj scope is  method4 only

        Example5 obj2=new Example5();
        obj2.method1();
        obj2.method2();
        obj2.method3();  // instance methods can call with object

        System.out.println("main method ended");

    }
}


// in furthur programs i need to explain very well