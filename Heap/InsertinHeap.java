import java.util.*;
public class InsertinHeap{
    public static void insert(ArrayList<Integer> list , int data){
        list.add(data);
       int  val = list.size() - 1;
        int parent = (val - 1)/2;
       
        while(list.get(val) < list.get(parent)){
              int temp = list.get(val);
              list.set(val,list.get(parent));
              list.set(parent,temp);   
              
              val = parent;
              parent = (val  - 1)/2;
        }

    }
    public static void main(String[] args) {
        ArrayList <Integer> list = new ArrayList<>();
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        insert(list,1);

       System.out.println(list);
    }
}
