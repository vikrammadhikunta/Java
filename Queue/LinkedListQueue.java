import java.util.*;

public class LinkedListQueue {
    
    public static class Node {
        int data;
        Node next;
    
        Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    public static class Queue {
        
        Node head = null;
        Node tail = null;

        public boolean isEmpty(){
            return (tail == null) && (head == null);
        }

        public void add(int data){
           Node newnode = new Node(data);

           if(head == null){
               head = tail =  newnode;
               return;
           }
           tail.next = newnode;
           tail = newnode;
        }

        public int remove(){
            if(isEmpty()){
                System.out.println("Queue Empty");
                return -1;
            }
            if(tail == head){
                tail = null;
                head = null;
            }
            int val = head.data;
            head = head.next;
            return val;
        }

        public int peek(){
            if(isEmpty()){
                System.out.println("Queue Empty");
                return -1;
            }
            return head.data;
        }
    }

    public static void main(String[] args) {
        Queue queue = new Queue();
        queue.add(1);
        queue.add(2);
        queue.add(3);
        
        System.out.println("Element at front: " + queue.peek());
        
        System.out.println("Removing element: " + queue.remove());
        System.out.println("Element at front after removal: " + queue.peek());
    }
}
