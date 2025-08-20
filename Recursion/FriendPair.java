public class FriendPair {
    public static int pair(int n){
        if(n == 1 || n == 2){
            return n;
        }
        int single = pair(n-1);
        int  couple = (n-1)*pair(n-2);
        return single + couple;
    }
    public static void main(String[] args) {
        int pair = pair(3);
        System.out.println(pair);
    }
}
