package day2;

public class choco {
    public static void main(String[] args) {
        int jar[]={10,20,30};
        int a=0,b=0,c=0;
       
        for(int n:jar){
           
            for(int i=1;i<=n;i++){
            if(i%3==1){
                a+=1;
            }
            else if(i%3==2){
                b+=1;
            }
            else if(i%3==0){
                c+=1;
            }
        }
    }
    
        System.out.println("a:"+a+" "+"b:"+b+" "+"c:"+c);

    }
    
}
