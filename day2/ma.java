package day2;
import java .util.Scanner;

public class ma {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int marks=scan.nextInt();
        if(marks<=100 && marks>=0){
           if(marks<=100 && marks>=90){
            System.out.println("A");
           }
           else if(marks<90 && marks>=75){
            System.out.println("B");
           }
           else if(marks<75 && marks>=60){
            System.out.println("C");
           }
           else if(marks<60 && marks>=40){
            System.out.println("D");
           }
           else if(marks<40 && marks>0){
            System.out.println("F");
           }
        }
        else{
            System.out.println("invalid input");
        }
    }
    
}
