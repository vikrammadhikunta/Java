import java.util.*;

public class DintoBin {
    
    public static void Binary(int n){
        int rev;
        int sum = 0;
        int i=0;
        while(n!=0){
            int pre = n%2;
            rev = (int)Math.pow(10,i) * pre;
            i++;
            sum = sum + rev;
            n /= 2;
        }
        System.out.print("Decimal Number :-  "+ sum);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number:- ");
        int n = sc.nextInt();
        Binary(n);
    }
}
