import java.util.*;

public class PrimeNum {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number :- ");
        int n = sc.nextInt();
        for(int i= 2 ; i<=Math.sqrt(n) ; i++){
            if(n % i == 0){
                System.out.print("It's not a Prime number " + n);
                return ;
            }
        }

        System.out.print("It's a Prime number " + n);

    }
}
