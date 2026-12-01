package day9;

public class fibo {
    public static void main(String[] args) {
        int n=5; 
        int first=0;
        int last=1;
        for(int i=1;i<=n;i++){
            System.out.println(first);
            int temp=first+last;
            first=last;
            last=temp;
        }
        //System.out.println(first);
    }
    
}
