package day2;

public class bk {
    public static void main(String[] args) {
        for(int i=1;i<=40;i++){
            if(i==19 || (i>=21 && i<=30)){
                continue;
            }
            if(i>35){
                break;
            }
            
            System.out.print(i+" ");
        }
    }
    
}
