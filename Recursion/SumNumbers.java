import java.util.Scanner;

public class SumNumbers {
    
    public static int sum (int n){
        
        if(n == 1){
            // System.out.println("The sum of N natural numbers :- "+ n);
            return n;
        }
        return n + sum(n-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 5;
        int t = sum(n);
        System.out.println(t);
    }
}
