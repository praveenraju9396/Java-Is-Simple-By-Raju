package com.basics.day03;
// we know the main method syntax public static void main(String[] args)
//(Q) is it possible to add other keywords except public static for main method?

public class DifferentMainMethod {
    strictfp synchronized final static public void main (){
        System.out.println("hello ,the above main method is differ from [public static void main(String[] args]) ");
    }
}

// returntype is always in front of the method only
// void main() is correct
// main void() is wrong syntax