import java.util.*;
public class Calculator {

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        char operator = sc.next().charAt(0);
        int sum;
        switch (operator) {
            case '+':
                 sum = num1 + num2;
                System.out.println(sum);
                break;
            case '-':
                 sum = num1 - num2;
                System.out.println(sum);
                break;
            case '*':
                 sum = num1 * num2;
                System.out.println(sum);
                break;
            case '/':
                 sum = num1 / num2;
                System.out.println(sum);
                break;
            case '%':
                 sum = num1 % num2;
                System.out.println(sum);
                break;
        
            default:
            System.out.println("Choose the right operator");
                break;
        }
    }
    
}