import java.util.*;
public class updateBit {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = 7 ;// 111
        int i = 1;// 001//010
        int c = 1<<i;
        int update = 0;
        if(update == 0){
            a = c ^ a;//101
            System.out.print(a);
        }else{
            a = c | a;//111
            System.out.print(a);
        }

    }
}
