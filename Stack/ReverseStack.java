import java.util.Stack;

public class ReverseStack {
    public static void PushatBot(Stack<Integer> s,int data){
        if(s.isEmpty()){
            s.push(data);
            return;
        }
        int top = s.peek();
        s.pop();
        PushatBot(s, data);

        s.push(top);
    }
    public static void rev(Stack<Integer> s){
        if(s.isEmpty()){
            return;
        }
        int val = s.pop();
        rev(s);
        PushatBot(s,val);
    }
    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
      
        rev(s);
        while (!s.isEmpty()) {
            System.out.println(s.peek());
            s.pop();
        }
    }
}
