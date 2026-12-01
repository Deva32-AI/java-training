package day15;
import java.util.ArrayList;
import java.util.Arrays;
public class mal {
    public static void main(String[] args) {
        ArrayList<Integer> arr=new ArrayList<>(Arrays.asList(1,2,3,4,5));
        int max=0;
        for(int i:arr){
           
            if(i>max){
                max=i;
            }
        }
        System.out.println(max);
    }
    
}
