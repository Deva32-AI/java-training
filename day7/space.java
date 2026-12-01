package day7;
import java.util.Scanner;
public class space {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        String s=scan.nextLine();
        int count=0;
        int l=s.length()-1;
        while(l>=0){
            char ch=s.charAt(l);
            if(ch==' '){
                count++;
            }
            l--;

            
        }
        System.out.println(count);
    }
}
