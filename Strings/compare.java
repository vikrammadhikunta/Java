import java.util.Scanner;

public class compare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str1 = "apple";
        String str2 = "mango";
        String str3 = "banana";


        if(str2.compareTo(str1) > 0 && str3.compareTo(str1) > 0 ){
            if(str2.compareTo(str3) > 0){
                System.out.println("Largest String is "+str2);
            }
            else{
                System.out.println("Largest String is "+str3);  
            }
        }
        else{
            System.out.println("Largest String is "+str1);  
        }

    }
}
