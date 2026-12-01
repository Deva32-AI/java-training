package day3;

public class as {
    public static void main(String[] args) {
        int letter=65;
        int k=0;
        int n=3;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print((char)(letter+k));
                k+=3;
            }
            System.out.println();
        }

    }
    
}
