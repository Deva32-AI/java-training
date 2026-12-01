package day10;

public class twop {
    public static void main(String[] args) {
        int[] arr={1,2,5,7,9};
        int t=9;
        int l=0;
        int r=arr.length-1;
        while(l<r){
            int sum=arr[l]+arr[r];
            if(sum==t){
                System.out.print(l+","+r);
                break;
            }
            else if(sum>t){
                r--;
            }
            else{
                l++;
            }
        }
    }
    
}
