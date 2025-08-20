import java.util.Scanner;

public class Powerof2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number :- ");
        int a = sc.nextInt();
        if(a == 1){
            System.out.print("Its not power of 2");
        }
        if((a & a-1) == 0){
            System.out.print("Its power of 2");
        }else{
            System.out.print("Its not power of 2");
        }
    }
}
