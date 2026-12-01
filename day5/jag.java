package day5;

public class jag {
    public static void main(String[] args) {
        int[][] a={{1,2,3,4},
                    {10,5,6},
                    {7,8,9,11},
                    {12,13,14}
                };

         for(int i=0;i<a.length;i++){
             for(int j=0;j<a[i].length;j++){
                 System.out.print(a[i][j]+" ");
             }
             System.out.println();
         }

        for(int[] row:a){
            for(int element:row){
                System.out.print(element+" ");
            }
            System.out.println();
        }
    }
    
}
