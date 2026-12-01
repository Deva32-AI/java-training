package day12;

public class bb {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        int k=3;
        int score=0;
        int max=0;
        for(int i=0;i<=arr.length-k;i++){
            score=0;
            for(int j=0;j<k;j++){
                int pos=j+1;
                score+=pos*arr[i+j];
            }
            if(score>max){
                max=score;
            }
        }
       
        System.out.print(max);
    }
    
}
