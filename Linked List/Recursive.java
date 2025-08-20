public class Recursive {
    public class Node {
        int data;
        Node next;

        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    public static int  Recursion(Node head,int key){
       if(head == null){
         System.out.println("The Key is not found.");
         return -1;
       }

       if(head.data == key){
        return 0;
       }

       int indx =  Recursion(head.next, key);
       if(indx == -1){
        return -1;
       }
       return indx + 1;
    }
    public static void main(String args[]){
       
    }
}
