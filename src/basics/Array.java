package basics;
import java.util.*;
    // creating user defined array example Student

 class Student {


     int a ;
     String b;
     public Student ( int a , String b) //Constructor hai ye same class name wala automatic call hojata hai without creating any object
     {
         this.a = a;
         this.b = b;
     }

}

public class Array {

    public static void main (String[] args)
    {
//       

        Scanner o = new Scanner(System.in);

        System.out.println("enter the total number of student details that you are going to enter : ");

        int size = o.nextInt();

        Student[] arr = new Student[size];  // this is called creating our own user defined data type like using student instead of string or int

        for(int i=0 ; i< arr.length ; i++)   // ye loop input le raha hai
        {
            //ye input loop ke through user defined data type wali array me input lene ka logic hai
            System.out.print("enter name : ");
            String abc = o.nextLine();
            o.nextLine();
            System.out.print("enter roll no : ");
            int abcd = o.nextInt();
            arr[i] = new Student(abcd,abc);
        }
        for(int i=0 ; i< arr.length ; i++)  // ye output lekin garbage value
        {
            // ye print ka logic hai
            System.out.println(arr[i]);
        }
        o.close();

    }
}
