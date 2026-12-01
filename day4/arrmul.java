package day4;
import java.util.Scanner;

public class arrmul {
    public static void main(String[] args) {
       Scanner scan=new Scanner(System.in);
       int r=scan.nextInt();
       int c=scan.nextInt();

       int[][] a=new int[r][c];
       int[][] b=new int[r][c];
       int[][] result=new int[r][c];


    System.out.println("A matrix");
    for(int i=0;i<r;i++){
        for(int j=0;j<c;j++){
            a[i][j]=scan.nextInt();
        }
    }

    System.out.println("B matrix");
      for(int i=0;i<r;i++){
        for(int j=0;j<c;j++){
            b[i][j]=scan.nextInt();
        }
    }

    System.out.println("Result matrix");
   for(int i=0;i<r;i++){
    for(int j=0;j<r;j++){
        for(int k=0;k<c;k++){
            result[i][j]+=a[i][k]*b[k][j];
        }
        System.out.print(result[i][j]+" ");
       
    }
    System.out.println();
}

 

    }
    
}
