import java.util.*;
public class ReverseNum {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number :- ");
        int num = sc.nextInt();
        int rev = 0;
        while(num != 0){
            int pre = num % 10;
            rev = rev*10 + pre;
            num = num/10 ;
        }
        System.out.println("Reverse Number is " + rev);
    }
}