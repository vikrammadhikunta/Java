import java.util.*;

public class UsingArrayList {

    public static  class  Stack {
        static ArrayList<Integer> list = new ArrayList<>();
        
        public static boolean isEmpty(){
           return list.size() == 0;
        }

        public static void  push(int data){
            list.add(data);
        }
        public static int pop(){
            // int val = list.get(list.size() - 1);
            int val = list.remove(list.size() - 1);
            return val;
        }

        public static int peek(){
            int val = list.get(list.size() - 1);
            return val;
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        Stack s = new Stack();

        s.push(1);
        s.push(2);
        s.push(3);

        while (!s.isEmpty()) {
            System.out.println(s.peek());
            s.pop();
        }
    }
}