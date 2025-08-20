public class ClearBit {
    public static void main(String[] args) {
        int a=7;//111
        int i = 1;//001
        int c = 1 << i;//010
            a = c ^ a;//101

            System.out.print(a);
    }
}
