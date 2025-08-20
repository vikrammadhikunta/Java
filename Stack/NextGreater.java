import java.util.*;
public class NextGreater {
    public static void main(String args[]){
       //This apporach is most important
       //T = O(n);
       int arr[] = {6,8,0,1,3};
       Stack<Integer> s = new Stack<>();

       int nxtGreater[] = new int[arr.length];

       for (int i = arr.length - 1; i >= 0 ; i--) {
               while (!s.isEmpty() && arr[s.peek()] <= arr[i]) {
                   s.pop();
               }

               if(s.isEmpty()){
                   nxtGreater[i] = -1;
               }else{
                     nxtGreater[i] = arr[s.peek()];
               }

               s.push(i);
       }

       for (int j = 0; j < nxtGreater.length; j++) {
        System.out.println(nxtGreater[j] + " ");
       }
    }
}
