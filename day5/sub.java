package day5;

public class sub {
    public static void main(String[] args) {
        int[] arr={10,20,30,40,50};
        int max=Integer.MIN_VALUE;
        for(int i=0;i< arr.length-1;i++){
            // if(arr[i]+arr[i+1]>max){
            //     max=arr[i]+arr[i+1];
            // }
            for(int j=i+1;j<=i+1;j++){
                 if(arr[i]+arr[j]>max){
                     max=arr[i]+arr[j];
                     System.out.println(arr[i]+arr[j]);
                 }
            }
        }
        //System.out.println(max);
    }
    
}
