package day3;

public class d {
    public static void main(String[] args) {
     
        int n=5;
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                if(i==1 || j==5 || i==5 || j==2){
                    System.out.print("* ");
                }
                else{ 
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
