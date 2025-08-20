import java.util.*;
public class Leapyear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int year = sc.nextInt();
        if(year % 4 == 0){
            if(year % 100 == 0){
                if(year % 400 == 0){
                    System.out.println(year + " It's a Leap year");
                }
                
            }
            else{
                System.out.println(year + " It's a Leap year");
                
            }
        }
        else {
            System.out.println(year + " It's not a Leap year");
        }
    }
}
