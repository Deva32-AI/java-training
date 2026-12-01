package day11;

public class tsum {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        int t=8;
        int s=0;
        int l=arr.length-1;
        
        while(s<l){
            int sum=arr[s]+arr[l];
            if(sum==t){
                System.out.println(arr[s]+" "+arr[l]);=
                return;
            }
            else if(sum>t){
                l--;
            }
            else{
                s++;
            }
            

        }
        System.out.println("no target element");

        
        
    }
    
}
