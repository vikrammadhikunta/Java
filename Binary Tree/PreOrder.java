import java.util.*;
public class PreOrder{

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    static class BinaryTree{
        static int idx = -1;
        public static Node buildTree(int nodes[]){
           idx++;
           if(nodes[idx] == -1){
            return null;
           }
           Node newNode = new Node(nodes[idx]);
           newNode.left = buildTree(nodes);
           newNode.right = buildTree(nodes);

           return newNode;
        }

        public static void PreOrder(Node root){
            if (root == null) {
                System.out.print("-1 ");
                return;
            }
            System.out.print(root.data + " ");
            PreOrder(root.left); 
            PreOrder(root.right); 
        }

        public static void InOrder(Node root){
            if (root == null) {
                System.out.print("-1 ");
                return;
            }
            PreOrder(root.left); 
            System.out.print(root.data + " ");
            PreOrder(root.right); 
        }

        public static void PostOrder(Node root){
            if (root == null) {
                System.out.print("-1 ");
                return;
            }
            PreOrder(root.left); 
            PreOrder(root.right); 
            System.out.print(root.data + " ");
        }
        // BFS (Breath First Search) ==>> PreOrder,InOrder and PostOrder
        // DFS (Depth First Search) ==>> Level Order Transveral

        //Level Order Transversal
        public static void levelOrder(Node root) {
            if (root == null) {
                return;
            }
        
            Queue<Node> q = new LinkedList<>();
            q.add(root);
            q.add(null); // Marker for level separation
        
            System.out.print(root.data + " "); // Print root's data once
        
            while (!q.isEmpty()) {
                Node curr = q.remove();
        
                if (curr == null) {
                    System.out.println(); // Print newline for level separation
                    if (q.isEmpty()) {
                        return;
                    } else {
                        q.add(null);
                    }
                } else {
                    if (curr.left != null) {
                        q.add(curr.left);
                    }
                    if (curr.right != null) {
                        q.add(curr.right);
                    }
                }
            }
        }
        
        
    }

    public static int height(Node root){
         if(root == null){
            return 0;
         }
         int lh = height(root.left);
         int rh = height(root.right);

         int height = Math.max(lh, rh) + 1;

         return height;
    }

    public static int count(Node root){
         if(root == null){
            return 0;
         }
         int lh = count(root.left);
         int rh = count(root.right);

         int height = lh + rh + 1;

         return height;
    }


    public static int SumTwoNodes(Node root){
         if(root == null){
            return 0;
         }
         int lh = SumTwoNodes(root.left);
         int rh = SumTwoNodes(root.right);

         int height = lh + rh + root.data;

         return height;
    }
    public static void main(String[] args) {
         int nodes[] = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
         BinaryTree tree = new BinaryTree();
         Node root = tree.buildTree(nodes);
        //  System.out.println(root.data);
        //  tree.PreOrder(root);
         tree.levelOrder(root);
         StringBuilder sb = new StringBuilder("");
    }
}