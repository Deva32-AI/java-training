import java.util.Scanner;
public class sc {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int choice=scan.nextInt();
        switch (choice) {
            case 1:
                System.out.println("tea");
                break;
            case 2:
                System.out.println("coffee");
        
            default:
                break;
        }
    }
}
