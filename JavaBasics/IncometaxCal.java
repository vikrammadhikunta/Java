import java.util.*;

public class IncometaxCal {
     public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
          int salary = sc.nextInt();
          float tax = 0;
          if(salary < 500000){
                tax = 0*salary;
               int total = (int)(salary - tax);
               System.out.println(total);
            }
            
            else if(salary < 1000000){
                tax = (20/100f)*salary;
                int total = (int)(salary - tax);
                System.out.println(total);
            }
            
            else{
                tax = (30/100f)*salary;
                 int total = (int)(salary - tax);
                 System.out.println(total);
            }

     }
}