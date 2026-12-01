package day8;

public class name {
    public static void main(String[] args) {

        int r = 5, c = 5;

        for (int i = 1; i <= r; i++) {

            // D
            for (int j = 1; j <= c; j++) {
                if (j == 2 || i == 1 || i == 5 || j == 5) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }

            System.out.print("   ");

            // E
            for (int j = 1; j <= c; j++) {
                if (j == 1 || i == 1 || i == 3 || i == 5) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }

            System.out.print("   ");

            // V
            for (int j = 1; j <= c; j++) {
                if ((j == 1 && i <= 4) ||
                    (j == 5 && i <= 4) ||
                    (i == 5 && j == 3)) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }

            System.out.print("  ");

            //A
            for(int j=1;j<=c;j++){
                if(j==1 &&(i==4 || i==5) ||
                    j==5 && (i==4 || i==5) ||
                    i==3 && (j==2|| j==4 || j==3) ||
                     j==3 && i==1 ||
                    i==2 && (j==2 || j==4)){
                        System.out.print("*");
                     }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();

        }
    }
}