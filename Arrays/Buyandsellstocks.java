public class Buyandsellstocks {
    public static void main(String[] args) {
        int price[] = {7,1,5,3,6,4};
        int bp = price[0];
        int sp;
        int max = Integer.MIN_VALUE;
        for(int i=1;i<price.length;i++){
             sp = price[i];
            max = Math.max(max,sp - bp);
            bp = Math.min(bp,price[i]);
        }
        System.out.println("Max Profit is : " + max);
    }
}
