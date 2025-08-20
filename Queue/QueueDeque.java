import java.util.*;
public class QueueDeque {
     
    static class Queue{
        Deque<Integer> d = new LinkedList<>();
        
        public  void add(int data){
            d.addLast(data);
        }
        public int remove(){
            return d.removeFirst();
        }

        public int peek(){
            return d.getFirst();
        }
    }
    public static void main(String[] args) {
        
    }
}
