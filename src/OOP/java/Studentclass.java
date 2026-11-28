package OOP.java;

import java.util.Scanner;
import java.util.Scanner;
public class Studentclass {
    // creat a data type
    public static class Student {
        String name;
        int rno;
        double hight;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("student x info");
        Student x = new Student();

        System.out.println("enter name :");
        x.name = sc.nextLine();
        System.out.println("enter roll no.: ");
        x.rno = sc.nextInt();
        System.out.println("enter hight");
         x.hight = sc.nextDouble();

//        pichle double ki value clear karne k liye
           sc.nextLine();

        System.out.println("student y ");
        Student y = new Student();

         y.name = sc.nextLine();
        System.out.println("enter roll no.:");
         y.rno = sc.nextInt();
        System.out.println("enter hight");
         y.hight = sc.nextDouble();

        System.out.println("name  "+x.name + "roll no. "+ x.rno +"high "+ x.hight);
        System.out.println("name  "+y.name + "roll no. "+ y.rno +"high "+ y.hight);

//        Student x = new Student(); // ek dabba jisme student ki info hogi / declaration
//       x.name = " vishnu";
//       x.rno = 76;
//       x.hight = 163.5;
//        System.out.println(x.name+" "+x.rno+" "+x.hight);


//        Student y = new Student();
//        y.name = "rajat";
//        y.rno = 88;
//        y.hight  = 166.5;
//
//        System.out.println(" name :"+y.name+"roll no.: "+y.rno+"Hight: "+y.hight);
//
//    }
    }
    }