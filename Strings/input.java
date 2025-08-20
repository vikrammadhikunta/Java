import java.util.Scanner;

public class input {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = "Vikram";
        String str2 = "Madhikunta";
        String str1 = new String("Vikram");

        // String name = sc.next();
        // System.out.print(name);
        
        // String k = sc.nextLine();
        // System.out.println();
        
        // String fullname = sc.nextLine();
        // System.out.print(fullname);

        System.out.println(str.length());
        String fullname = str + str2;
        System.out.println(fullname);
        System.out.println(fullname.charAt(0));

    }
}