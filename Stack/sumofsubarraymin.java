import java.util.*;

class sumofsubarraymin {
    public void nextsmall(int arr[], int nextsmaller[]) {
        Stack<Integer> s = new Stack<>();
        for (int i = arr.length - 1; i >= 0; i--) {
            while (!s.isEmpty() && arr[s.peek()] > arr[i]) { 
                s.pop();
            }
            nextsmaller[i] = s.isEmpty() ? arr.length : s.peek();
            s.push(i);
        }
    }

    public void prevsmall(int arr[], int prevsmaller[]) {
        Stack<Integer> s = new Stack<>();
        for (int i = 0; i < arr.length; i++) {
            while (!s.isEmpty() && arr[s.peek()] >= arr[i]) { 
                s.pop();
            }
            prevsmaller[i] = s.isEmpty() ? -1 : s.peek();
            s.push(i);
        }
    }

    public int sumSubarrayMins(int[] arr) {
        int nextsmaller[] = new int[arr.length];
        int prevsmaller[] = new int[arr.length];

        nextsmall(arr, nextsmaller);
        prevsmall(arr, prevsmaller);
        System.err.println(Arrays.toString(nextsmaller));
        System.err.println(Arrays.toString(prevsmaller));
        long result = 0;
        int mod = 1_000_000_007;
        for (int i = 0; i < arr.length; i++) {
            int a = nextsmaller[i] - i; // Number of subarrays ending at arr[i]
            int b = i - prevsmaller[i]; // Number of subarrays starting at arr[i]
            result = (result + (long) a * b * arr[i]) % mod;
        }

        return (int) result;
    }

    public static void main(String[] args) {
        sumofsubarraymin sol = new sumofsubarraymin();
        int[] arr = {71, 55, 82, 55};
        System.out.println(sol.sumSubarrayMins(arr)); // Expected Output: 593
    }
}
