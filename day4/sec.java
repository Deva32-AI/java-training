package day4;
import java.util.Scanner;
public class sec {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int lar=Integer.MIN_VALUE,slar=Integer.MIN_VALUE;
        int n=scan.nextInt();
        int[] arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=scan.nextInt();
            if(arr[i]>lar && arr[i]!=lar){
                int temp=lar;
                lar=arr[i];
                slar=temp;
                
            }
            else if(arr[i]>slar && arr[i]!=lar){
                slar=arr[i];
            }
        }

        System.out.println("largest: "+lar);
        if(slar!=Integer.MIN_VALUE){
        System.out.println("second largest: "+slar);
        }
        else{
            System.out.println("None");
        }
        

    }
    
}
