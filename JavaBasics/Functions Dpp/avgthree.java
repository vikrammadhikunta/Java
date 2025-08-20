import java.util.*;
public class avgthree {
    public static int avg(int a,int b,int c){
        return (a+b+c)/3;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 ,num2,num3;
        num1 = sc.nextInt();
        num2 = sc.nextInt();
        num3 = sc.nextInt();
        int avg = avg(num1,num2,num3);
        System.out.print(avg);
    }
}