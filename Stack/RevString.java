import java.util.Stack;

public class RevString {
    public static String Revstring(Stack<Character> s,String a){
         String empty = "";
         for (int i = 0; i < a.length(); i++) {
            s.push(a.charAt(i));
         }

         while(!s.isEmpty()){
            char ch = s.pop();
            empty += ch;
         }
         return empty;
    }
    public static void main(String[] args) {
        Stack<Character> s = new Stack<>();
        String a = "apple";
        String rev = Revstring(s,a);
        System.out.println(rev);
    }
}
