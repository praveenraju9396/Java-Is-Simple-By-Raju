package com.basics.methods.noreturntypewithparameters;

public class Example1 {
    static void addition(int a,int b){
        System.out.println("addition method called");
        System.out.println("sum of two numbers is "+(a+b));

    }
    public static void main(String[] args){
        System.out.println("main method started ");
//        addition();   here we get error becuse of we are not passing the arguments
        addition(2,3);  // here we are passing the arguments so 2,3 values are stored in a,b
        System.out.println("main method ended ");
    }
}

//
//i need this entire flow in a paragraph
//When we execute a Java program, the JVM first identifies the main() method and starts execution from it.
// First, the statement System.out.println("main method started"); executes and displays main method started in the console.
// Next, the statement addition(2,3); is executed, which is called a method call.
// Here, 2 and 3 are called arguments, and they are passed to the addition() method.
// The values 2 and 3 are received by the parameters a and b respectively in the method declaration static void addition(int a, int b).
// Now, the execution temporarily moves from the main() method to the addition() method.
// First, System.out.println("addition method called"); executes and displays addition method called.
// Next, the statement System.out.println("sum of two numbers is " + (a+b)); executes, where a contains 2 and b contains 3, so the addition operation produces 5 and displays sum of two numbers is 5.
// Since the addition() method has completed its execution and it is a void method, it does not return any value; execution simply comes back to the main() method at the statement immediately following the method call.
// Finally, System.out.println("main method ended"); executes and displays main method ended. Thus, the complete execution starts from the main() method, moves to the addition() method when it is called, completes its statements, returns to the calling method, and continues with the remaining statements.

// ***
// Remember: Method call → Arguments pass → Parameters receive → Method body executes → Return to calling method → Remaining statements execute.
