package day4;
import java.util.Scanner;
public class arr {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=scan.nextInt();
        }
    //    for(int j:arr){
    //     System.out.print(j+" ");
    //    }
       System.out.println();
       System.out.print("[");

       
       for(int i=arr.length-1;i>=0;i--){
        System.out.print(arr[i]);
        if(i!=0){
            System.out.print(", ");
        }
       }
       System.out.print("]");


    }
    
}
