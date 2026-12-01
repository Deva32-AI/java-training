package day10;

class arth{
    void div(int a,int b) throws Exception{
        int r=a/b;
    }
}

public class ths {
    public static void main(String[] args) {
        arth obj=new arth();
        try{
            obj.div(10,0);
        }
        catch(Exception e){
            System.out.println(e);
        }

    }
}
