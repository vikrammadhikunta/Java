import java.util.Scanner;

public class ClearithBits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = 15;// 1111
        int i = 1;
        int j = 2;
        int c;
        int d;
       
         c = a & (1>>(i - 1));
        
            d = a & (~0<<(j+1));
        
        int f = c | d;
        System.out.println(f);

    }
}
