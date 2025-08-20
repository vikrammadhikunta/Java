import java.util.*;

public class sumofdigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       System.out.print("Enter a number:- ");
        int n = sc.nextInt();
        int sum = 0;
        
        while(n != 0){
            int pre = n % 10;
            sum  += pre;
            n /= 10;
        }

        System.out.println("Sum of digit's :- "+sum);
    }
}
