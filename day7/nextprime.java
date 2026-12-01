package day7;

public class nextprime {
    public static void main(String[] args) {
        int n=11;
    
        boolean prime=false;
        while(prime!=true){
            prime=true;
            n++;
          for(int i=2;i<n;i++){
            if(n%i==0){
                prime=false;
                break;
            }
         }
}
System.out.print(n);
    
}
}
