
import java.util.*;
public class BintoDec {
    
    public static void Decimal(int n){
        int dec;
        int sum = 0;
        int i=0;
        while(n != 0){
            int pre = n%10;
            dec = (int)Math.pow(2,i) * pre;
            i++;
            sum = sum + dec;
            n /= 10;
        }
        System.out.print("Decimal Number :- " + sum);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number:- ");
        int n = sc.nextInt();
        Decimal(n);
    }
}
