package com.basics.methods.noreturntypenoparameters;

//Create a Java program to display student details and calculate the total marks, average marks and result using methods that have:
//        - No return type (void)
//- No parameters (())


public class Example6 {
    String name="praveen";
    int id = 101;

    float m1=92;
    float m2=93;
    float m3=94;

    void studentDetails(){
        System.out.println("student name is:"+name);
        System.out.println("student id is:"+id);
    }
    void studentMarks(){

        System.out.println("sub1 marks is:"+m1);
        System.out.println("sub 2 marks is:"+m2);
        System.out.println("sub 3 marks is:"+m3);

    }
    void studentTotalMarks(){
        float totalMarks=(m1+m2+m3);
        System.out.println(id+""+"total marks is:"+""+totalMarks);
    }

    void studentAverageMarks(){
        float averageMarks= (m1+m2+m3)/3;
        System.out.println(name +"average marks is:"+averageMarks);
        if(averageMarks>50){
            System.out.println(name + "is passed");
        }else{
            System.out.println(name + "is failed");
        }
    }

    public static void main() {
        System.out.println("main method started");
        Example6 obj = new Example6();
        obj.studentDetails();
        obj.studentMarks();
        obj.studentTotalMarks();
        obj.studentAverageMarks();

    }
}
