import java.util.Scanner;

public class FastExpo {

    public static int fastexpo(int a,int n){

        if(n == 0){
            return 1;
        }
        int expo = fastexpo(a, n/2)* fastexpo(a, n/2);
        if(n%2 == 0){
           return expo;
        }
        else{
            return a*expo;
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = 2;
        int n = 3;
        System.out.println(fastexpo(a,n));
    }
}
