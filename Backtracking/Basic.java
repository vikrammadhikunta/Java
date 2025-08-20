public class Basic {
    public static void print(int a[],int idx){
        if(idx == a.length){
         return;
        }
        a[idx] = idx + 1;
        print(a, idx + 1);
        a[idx] -= 2;
    }
    public static void main(String[] args) {
        int a[] = {1,2,3,4,5};
        print(a,0);
        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i] + " ");
        }
    }
}