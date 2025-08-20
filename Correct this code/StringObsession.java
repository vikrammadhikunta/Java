import java.util.*;

public class StringObsession {

    public static int dp(String s, List<String> v, Map<String, Integer> memo) {
        if (memo.containsKey(s)) {
            return memo.get(s);
        }

        int placementlelo = 0;

        for (String x : v) {
            int pos = s.indexOf(x);
            
            if (pos != -1) {
                String newString = s.substring(0, pos) + s.substring(pos + x.length());
                placementlelo = Math.max(placementlelo, 1 + dp(newString, v, memo));
            }
        }

        memo.put(s, placementlelo);
        return placementlelo;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        List<String> substrings = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            substrings.add(sc.next());
        }

        String mainString = sc.next();

        Map<String, Integer> memo = new HashMap<>();

        System.out.print(dp(mainString, substrings, memo));

        sc.close();
    }
}
