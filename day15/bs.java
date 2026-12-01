package day15;

class binary{
    int bina(int[] arr,int n,int key){
        int f=0;
        int l=n-1;
        while(f<=l){
            int mid=(f+l)/2;
            if(arr[mid]==key){
                return mid;
            }
            else if(arr[mid]>key){
                l=mid-1;
            }
            else{
                f=mid+1;
            }
        }
        return -1;
    }
    
}
public class bs {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        int key=8;
        int n=arr.length;

        binary ob=new binary();
        int result=ob.bina(arr, n, key);
        if(result!=-1){
            System.out.println("element found at index: "+result);
        }
        else{
            System.out.println("not found!");
        }
    }
    
}
