public class ClearlastBits {
    public static void main(String[] args) {
        int a = 15;//111
        int b = ~0;//111
        int i = 2;
        int c = b << i;//100
        System.out.print(a & c);
    }
}
