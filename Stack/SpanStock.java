import java.util.*;
public class SpanStock {
    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        int stock[] =  {100,80,60,70,60,85,100};
        int span[] = new int[stock.length];

        span[0] = 1;
        s.push(0);

        for(int i=1;i<stock.length;i++){
            int j = stock[i];
            while(!s.isEmpty() && j > stock[s.peek()]){
                s.pop();
    
            }
            if(s.isEmpty()){
               span[i] = i + 1;
            }else{

                int pre = s.peek();
                span[i] = i - pre;
            }
            s.push(i);
        }

        for (int i = 0; i < span.length; i++) {
            System.out.println(span[i] + " ");
        }
    }
}
