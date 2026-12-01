package day15;

public class maxc {
    public static void main(String[] args) {
        int[][] a={{1,2,3},{4,5,6},{7,8,9}};
        
        for(int i=0;i<a.length;i++){
            int max=a[0][i];
            for(int j=0;j<a.length;j++){
                if(a[j][i]>max){
                    max=a[j][i];
                }
            }
            System.out.println("column "+(i+1)+":"+max);
        }
    }
    
}
