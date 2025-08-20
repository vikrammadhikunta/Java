import java.util.*;


public class UsingLinkedList {

    public static class Node {
       int data;
       Node next;

       Node (int data){
          this.data = data;
          this.next = null;
       }
    }

    public static class Stack{
        static Node head = null;
        
        public static boolean isEmpty(){
            if(head == null){
                return true;
            }
            return false;
        }


        public static void push(int data){
            Node temp = new Node(data);
            if(!isEmpty()){
                head = temp;
                return;
            }
            temp.next = head;
            head = temp;
        }

        public static int pop(){
            int val = head.data;
            if(!isEmpty()){
                
                return -1;
            }
            head = head.next;
            return val;
        }

        public static int peek(){
            int val = head.data;
            if(!isEmpty()){
                
                return -1;
            }
            return val;
        }

    }
    public static void main(String[] args) {
        
    }
}
