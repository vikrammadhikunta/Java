import java.util.*;
public class compass {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = "WNEENESENNN";
        int x = 0;
        int y = 0;
        for (int i = 0; i < str.length(); i++) {
            if(str.charAt(i) == 'N'){
                y++;
            }
            else if(str.charAt(i) == 'S'){
                y--;
            }
            else if(str.charAt(i) == 'E'){
                x++;
            }
              else{
                x--;
            }
        }

        double result = Math.sqrt(x*x + y*y);
        System.out.println(result);
    }
}