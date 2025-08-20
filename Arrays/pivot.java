public class pivot {
    public static int Binarysearch(int key, int arr[], int start, int end) {
        while (start <= end) {
            int mid = (start + end) / 2;
            if (key == arr[mid]) {
                return mid;
            } else if (arr[start] <= arr[mid]) {
                if (key >= arr[start] && key < arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            } else {
                if (key > arr[mid] && key <= arr[end]) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }
        }
        return - 1;
    }
    public static void main(String[] args) {
        
        int a[] = {4,5,6,7,0,1,2};
        int key = 3;
        int found = Binarysearch(key,a,0,a.length-1);
     System.out.println(found);
       

    }
    
}