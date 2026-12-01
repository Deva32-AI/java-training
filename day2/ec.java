package day2;

public class ec {
    public static void main(String[] args) {
        int t_count=0,d_count=0;
        int[] tn={1,2,1,1,1,1,2,2,2,2,1,1,1};
        for(int n:tn){
            if(n==1){
                t_count++;
            }
            else if(n==2){
                d_count++;
            }
        } 
        if(t_count>d_count){
            System.out.println("tvk won");
        }
        else if(d_count>t_count){
            System.out.println("dmk won");
        }
        else{
            System.out.println("re-election");
        }
    }
    
}
