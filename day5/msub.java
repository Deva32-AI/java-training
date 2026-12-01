package day5;
import java.util.Arrays;
public class msub {
    public static void main(String[] args) {
        int max=Integer.MIN_VALUE;
        int[] arr={10,60,30,40,50};
        int[] ind=new int[2];
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j]>max){
                    max=arr[i]+arr[j];
                    ind[0]=i;
                    ind[1]=j;

                }
            }
        }
        System.out.println(max);
        System.out.println(Arrays.toString(ind));
    }
    
}
