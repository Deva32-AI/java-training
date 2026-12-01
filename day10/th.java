package day10;
import java.util.Scanner;
public class th {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int[] age={1,2,-3,-1,2};
        
        int sum=0;

        
        for(int i=0;i<age.length;i++){
            try{
            if(age[i]<=0){
                throw new Exception("invalid age: "+age[i] );
            }
            else{
                sum+=age[i];
            }
        }
        catch(Exception e){
        System.out.println(e.getMessage());
    }
    }
    

    
    System.out.println(sum);

    }
    
}
