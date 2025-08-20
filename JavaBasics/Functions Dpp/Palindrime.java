import java.util.Scanner;

public class Palindrime {
    public static boolean  isPaindrome(int n){
      int  real = n;
      int sum = 0;
      
    while(n != 0){
        int pre= n%10;
        sum = sum*10 + pre;
        n = n/10;
    }
         if(real == sum){
            return true;
         }
         return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a num :- ");
        int n = sc.nextInt();
        System.out.print(isPaindrome(n));
    }
}
