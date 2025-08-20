import java.util.Scanner;

public class FibonacciNum {

    public static int fibonacciNum(int n){
        if(n == 0  || n == 1){
            return n;
        }
        return fibonacciNum(n-1) + fibonacciNum(n-2);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        int t = fibonacciNum(5);
        System.out.println(t);
    }
}
