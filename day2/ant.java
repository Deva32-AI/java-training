package day2;

public class ant {
    public static void main(String[] args) {
        //ants on the rail

        int arr[]={1,-1,1,-1,1};
        int count=0;
        for(int i=0; i<arr.length; i++){
            if(arr[i]==-1){
                count++;
            }
        }
        System.out.println(count);
    }
}
    
    

