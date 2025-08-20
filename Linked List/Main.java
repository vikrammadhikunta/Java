

public class Main {
    
    class Node {
        int data;
        Node left;
        Node right;
    
        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    Node constructDLL(int arr[]) {
        Node head = new Node(arr[0]);
        Node temp = head;
        Node prev = null;
        for (int i = 0; i < arr.length - 1; i++) {
            Node newNode = new Node(arr[i + 1]);
            temp.left = prev;
            temp.right = newNode;
            prev = temp;
            temp = temp.right;
        }
        temp.right = null;
        return head;
    }

    void printDLL(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.right;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Main obj = new Main();
        int[] arr = {1, 2, 3, 4, 5};
        Node head = obj.constructDLL(arr);
        obj.printDLL(head);
    }
}
