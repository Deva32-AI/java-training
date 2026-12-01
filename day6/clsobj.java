package day6;
import java.util.Scanner;

class rectangle{
     int length;
    private int width;

    public rectangle(int length,int width){
        this.length=length;
        this.width=width;
    }

    public int area(){
        return length*width;
    }
}



public class clsobj {
    public static void main(String[] args) {

        Scanner scan=new Scanner(System.in);
        int length=scan.nextInt();
        int width=scan.nextInt();

        rectangle obj1=new rectangle(length,width);

        System.out.println(obj1.area());
        
        
    }
    
}
