import java.util.Scanner;

public class IncreasingOrder {

    public static void print(int n){
        if(n == 1){
            System.out.println(n);
            return;
        }
        print(n-1);
        System.out.println(n);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 10;
        print(n);
    }
}
