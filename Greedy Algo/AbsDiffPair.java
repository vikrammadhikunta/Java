import java.util.Arrays;

public class AbsDiffPair {
    public static void main(String[] args) {
        int A[] = {1,2,3};
        int B[] = {2,1,3}; 
        int min = 0;

        Arrays.sort(A);
        Arrays.sort(B);

        for(int i= 0 ;i < A.length ; i++){
            int diff = Math.abs(A[i] - B[i]);
            min += diff;
        }
        System.out.println(min);
    }
}
