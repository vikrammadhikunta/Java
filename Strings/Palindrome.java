import java.util.Scanner;

import java.util.*;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str= sc.next();
        int mid = (0 + str.length() - 1 )/2;
        for(int i=0;i<mid;i++){
            if(str.charAt(i) != str.charAt(str.length() - i -1)){
                System.out.println("It's not a palindrome");
                return;
            }
        }

        System.out.println("It's a Palindrome");
    }
}
