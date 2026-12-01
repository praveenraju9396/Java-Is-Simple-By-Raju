package com.basics.day03;
//(Q) can we have multiple classes in one java file where each class contains main method?

class MultipleClassesWithMainMethod {
    static void main() {
        System.out.println("hi");
    }
}

class MultipleClassesWithMainMethod1 {
    static void main() {
        System.out.println("hello");
    }
}

class MultipleClassesWithMainMethod2 {
    static void main() {
        System.out.println("namasthey");
    }
}

//EXPLANATION:-
//BASED ON THE ABOVE SCENARIO YES WE HAVE N NUMBER OF CLASSES IN ONE JAVA FILE BUT THE ABOVE PROGRAM OUTPUT IS HI ONLY
// JVM CONSIDER THE FIRST MAIN METHOD ONLY
//WE CAN DO INDIVIDUAL RUN ON EACH AND EVERY CLASS THEN ONLY WE CAN RUN ABOVE 3 CLASSES OTHERWISE THE OUTPUT IS HI ONLY.


