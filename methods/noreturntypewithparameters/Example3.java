package com.basics.methods.noreturntypewithparameters;
import java.util.Scanner;
// how the values are taking from scnner class
//write a calculator program based on with parameters and without returntype and take values from console

public class Example3 {
    void addition(int a,int b){
        System.out.println("addition method called");
        System.out.println(a+b);
    }
    void subtraction(int a, int b){
        System.out.println("subtraction method called");
        System.out.println(a-b);

    }
    void multiplication(int a, int b){
        System.out.println("multiplication method called");
        System.out.println(a*b);

    }
    void division(int a,int b){
        System.out.println("divison method called ");
        System.out.println(a/b);

    }
    void modulodivision(int a,int b){
        System.out.println("modulodivison method called");
        System.out.println(a%b);

    }
    public static void main(String[] args){
        System.out.println("main method started");
        Scanner sc = new Scanner(System.in);
        System.out.println("enter first value you want");
        int a = sc.nextInt();
        System.out.println("enter second number you want");
        int b = sc.nextInt();
        Example3 obj = new Example3();
        obj.addition(a,b);
        obj.subtraction(a,b);
        obj.multiplication(a,b);
        obj.division(a,b);
        obj.modulodivision(a,b);
        System.out.println("main method ended");
        sc.close();
    }


}
