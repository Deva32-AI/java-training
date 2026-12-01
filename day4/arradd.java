package day4;
import java.util.Scanner;
public class arradd {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int r=scan.nextInt();
        int c=scan.nextInt();
        int[][] arr1=new int[r][c];
        int[][] arr2=new int[r][c];
        int[][] arr3=new int[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                arr1[i][j]=scan.nextInt();
            }
        }

        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                arr2[i][j]=scan.nextInt();
            }
        }

        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
            arr3[i][j]=arr1[i][j]+arr2[i][j];
            System.out.print(arr3[i][j]+" ");
            }
            System.out.println();
        }
        
       
    }
    
}
