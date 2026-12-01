package day5;

public class win {
    public static void main(String[] args) {
        int[] arr={60,20,30,40};
        int sum=0,k=2,max=0;
        for(int i=0;i<k;i++){
            sum+=arr[i];
            max=sum;
            
        }
        System.out.println(sum);
            for(int i=k;i<arr.length;i++){
                sum=sum-arr[i-k]+arr[i];
                System.out.println(sum);
                if(sum>max){
                max=sum;
            }
            }
            
        
        System.out.println(max);
    }
    
}
