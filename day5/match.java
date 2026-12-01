package day5;
import java.util.Stack;
public class match {

    public static boolean isbalanace(String s){
         Stack<Character> stack=new Stack<>();

        //loop each char in string
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);

            if(ch == '{'){
            stack.push('}');
            }
            else if(ch=='['){
                stack.push(']');
            }
            else if(ch=='('){
                stack.push(')');
            }
            else if(ch == '}' || ch==']' || ch==')'){
                if(stack.isEmpty() || stack.pop()!=ch){
                    return false;
                }
            }
        }
        return stack.isEmpty();
       
    }


    public static void main(String[] args) {
       
        String test1="{}[";

        System.out.println(isbalanace(test1));
    }
    
}
