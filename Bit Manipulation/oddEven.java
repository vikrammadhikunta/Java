import java.util.Scanner;

public class oddEven {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number :- ");
        int a = sc.nextInt();
        if((a & 1) == 1){
            System.out.print("It's a odd number.");
        }
        else{
            System.out.print("It's a Even number");
        }
    }
}