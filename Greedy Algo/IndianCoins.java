import java.util.*;
// import java.util.Comparator;

public class IndianCoins {
    public static void main(String[] args) {
        Integer money[] = {1,2,5,10,20,50,100,500,2000};

        Arrays.sort(money,Comparator.reverseOrder());

        int v = 121;
        int ans = 1;

        ArrayList<Integer> ll = new ArrayList<>();
        
        for(int i = 0 ;i<money.length ;i++){
            if(v >= money[i]){
                while (v >= money[i]) {
                    v = v - money[i];
                    ans++;    
                    ll.add(money[i]);
                }

            }
        }
       System.out.println(ans);

       for (int i = 0; i < ll.size(); i++) {
        System.out.println(ll.get(i) + " ");
       }
    }
}
