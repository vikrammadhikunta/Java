import java.util.Scanner;

public class LastOccurance {

    public static int check(int a[],int key,int index){
        if(index == a.length){
            return -1;
        }
        if(a[index] == key){
           int t =  check(a, key, index + 1);
           if(t >= index){
              return t;
           }
           return index;
        } 

        return check(a, key, index + 1);
    }
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        int a[] = {1,2,3,4,3};
        System.out.println(check(a,3,0));
    }
}
