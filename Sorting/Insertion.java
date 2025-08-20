public class Insertion {
    public static void main(String[] args) {
        int a[] = {5,4,3,2,1};
        for (int i = 1; i < a.length; i++) {
            int j=i;
            while (j>0 && a[j] < a[j-1]) {
                int temp  = a[j];
                a[j] = a[j-1];
                a[j-1] = temp;
                j--;
            }
        }

        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i]+",");
        }
    }
}
