package day7;
import java.util.Scanner;
public class diwali {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("enter no of problem");
        int n=scan.nextInt();
        System.out.println("enter travelling time");
        int p=scan.nextInt();
        int timeleft=240-p;
        int work=0;int rem=0;

       
        for(int i=1;i<=n;i++){
            rem+=i*5;
            if(rem<=timeleft){
                
                work++;
                
            }
            else{
                break;
            }
        }

        System.out.println(work);
    }
    
}
