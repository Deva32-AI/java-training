package day2;

public class pn {
    public static void main(String[] args) {
       int count=0;
        for(int i=2;i<50;i++){
             boolean isprime=true;
             
            
                for(int j=2;j<i;j++){
                    if(i%j==0){
                        isprime=false;
                         break;
                     }
                }
            
             if(isprime){
           System.out.print(i+" ");
                 
                 }
         }
         



    // int prime=6;
    // boolean isprime=true;
    // for(int i=2;i<prime;i++){
    //     if(prime%i==0){
    //         System.out.println("not a prime");
    //         isprime=false;
    //         break;
    //     }
    // }
    // if(isprime){
    //     System.out.println(prime+" is a prime");
    // }
        
    }
    
}
