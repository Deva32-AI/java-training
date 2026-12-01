import java.util.Scanner;

public class ins {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.print("enter the marital status:");
        String marital=scan.nextLine();
        if(marital.equals("UM") || marital.equals("um")){
            System.out.print("enter your gender(m/f):");
            char gender=scan.next().charAt(0);
            System.out.print("enter your age:");
            int age=scan.nextInt();
            if(gender=='m' || gender=='M'){
                if(age>30){
                    System.out.println("insurance granted");
                }
            }
            else if(gender=='f' || gender=='F'){
                if(age>25){
                     System.out.println("insurance granted");
                }
            }
            else{
                 System.out.println("insurance not granted");
            }
        }
        else if(marital.equals("m") || marital.equals("M")){
            System.out.println("insurance granted");
        }
        else{
            System.out.println("invalid input");
        }
    }
}
