import java.util.Scanner;

public class ArraySort {
    public static boolean check(int a[],int index){
        if(index == a.length - 1){
            return true;
        }

        if(a[index] > a[index + 1]){
            return  false;
        }

        return check(a, index + 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = {1,2,3,4};
        System.out.println(check(a,0));
    }
}
