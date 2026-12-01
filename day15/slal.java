package day15;
import java.util.ArrayList;
import java.util.Arrays;

public class slal {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>(Arrays.asList(-7,-7,-7));
        int max=Integer.MIN_VALUE;
        int smax=Integer.MIN_VALUE;
        for(int i:list){
            if(max<i && i!=max){
                smax=max;
                max=i;
            }
            else if(smax<i && max!=i){
                smax=i;
            }
        }
        if(smax==Integer.MIN_VALUE){
            System.out.println("not sec largest");
            return;
        }
        System.out.println(smax);
    }
    
}
