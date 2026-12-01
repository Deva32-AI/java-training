package day15;

import java.util.ArrayList;
import java.util.Arrays;

public class rdal {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>(Arrays.asList(1,2,2,3,3,3,4,4));
        ArrayList<Integer> nlist=new ArrayList<>();
        for(int i=0;i<list.size();i++){
            if(!(nlist.contains(list.get(i)))){
                nlist.add(list.get(i));
            }
        }
        System.out.println(nlist);
        
    }
    
}
