

public class LinkedList {

    class Node {
        int data;
        Node next ;
    
        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;

    static int size;
   
  
    public  void addFirst(int data){
        Node newnode  = new  Node(data);
        if(head == null ){
           head = newnode;
           tail = newnode;
           size++;
           return;
        } 
      newnode.next = head;
      head = newnode;
      size++;  
    }

    public void addMid(int indx,int data){
        if(indx == 0){
            addFirst(data);
            return;
        }
        Node newnode  = new  Node(data);
        Node temp =  head;
        int idx1 = 0;

        while(idx1 < indx - 1){
            temp = temp.next;
            idx1++;
        }
 
        newnode.next = temp.next;
        temp.next = newnode;
        size++;
    }

    public void print(){
        Node temp = head;

        while(temp.next != null){
            System.out.println(temp.data + " ");
            temp = temp.next;
        }
    }

    public int deleteFirst(){
        if (size == 0) {
            System.out.println("Linked List is empty");
            return Integer.MIN_VALUE;
        }
            
        if(size  == 0){
            int val = head.data;
            head = tail = null;
            size--;
            return val;
        }
        
        int val = head.data;
        head = head.next;
        size--;
        return val;
    }

    public int deleteLast(){
        if (size == 0) {
            System.out.println("Linked List is empty");
            return Integer.MIN_VALUE;
        }
            
        if(size  == 1){
            int val = head.data;
            head = tail = null;
            size--;
            return val;
        }
       Node temp = head;
       Node pre = head;
       while(temp != null){
           pre = temp;
           temp  = temp.next;
       }
       int val = pre.next.data;
       pre.next = null;
       tail = pre;
       size--;
       return val;
    }
    public static void main(String args[]){
        LinkedList ll = new LinkedList();
        ll.addFirst(1);
        ll.addFirst(2);
        ll.addFirst(3);


        
    }
}