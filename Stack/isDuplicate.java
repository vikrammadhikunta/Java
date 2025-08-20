import java.util.Stack;

public class isDuplicate {

    public static boolean isValid(String str){
      Stack<Integer> s = new Stack<>();
      
      for (int i = 0; i < str.length(); i++) {
        char ch = str.charAt(i);
       
        if(ch == ')'){
            int count = 0;
            while (s.peek() != '(') {
                s.pop();
                count++;
            }
            if (count < 1) {
                return true;
            }
            else{
                return false;
            }

        }
        else{
            s.push(ch);
        }

      }
    }
    public static void main(String[] args) {
        String str1 = "((a+b))";
        String str2  = "(a+b)";
        System.out.println(isValid(str1));
    }
}
