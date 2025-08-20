import java.util.Scanner;

public class Getithbit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a=5;
        int i = 0;
        int c = 1 << i;

        if((c & 1) == 1){
            System.out.print("Get ith Bit " + 1);
        }
        else{
            System.out.print("Get ith Bit " + 0);
        }  
    }
}
