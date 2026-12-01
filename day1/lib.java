 import java.util.Scanner;
 class lib{
     public static void main(String[] args){
         Scanner sc= new Scanner(System.in);
        int day=sc.nextInt();
         if(day==1){
             System.out.println("no fine");
        }
        else if(day>=2 && day<=5){
         System.out.println("50rs fine");
        }
        else if(day>=6 && day<=10){
         System.out.println("100rs fine");
        }
        else if(day>=11 && day<=30){
         System.out.println("150rs fine");
        }
     else{
      System.out.println("your membership may be terminated");
      }
       
      sc.close();
   }
 }