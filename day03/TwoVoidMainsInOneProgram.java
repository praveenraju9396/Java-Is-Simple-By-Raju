package com.basics.day03;
//(Q)CAN WE WRITE TWO VOID NAMES WITH SAME PARAMETERS IN OUR PROGRAM?
public class TwoVoidMainsInOneProgram {
    void main(){
        System.out.println("hi");
    }

//    void main(){
//        System.out.println("hi");
//    }  here we get error because of tha above 2 metods have same names and same parameters

    void main(String[] args){
        System.out.println("hello");
    }

}
//EXPLANATION:-
// NO,WE CANNOT WRITE WITH SAME ARGUMENTS,BUT WE CAN WRITE TWO VOIDS WITH DIFFERENT ARGUMENTS
//HERE THE OUTPUT IS HELLO ONLY BECAUSE OF PRIORITY GOES TO (String[] args)
//incase (String[] args) is not present in our code then first method is going to executed.