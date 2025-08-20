public class BinarySearch {
    public static int Binarysearch(int key,int arr[],int start,int end){
        int index;
        while(start<=end){
          int mid =   (start + end)/2;
          if(key == arr[mid]){
             index = mid;
             return mid;
          }  

         else if(arr[mid] > key){
             Binarysearch(key, arr, mid + 1 , end);
          }

          else{
              Binarysearch(key, arr, start, mid - 1);
          }
        
        }
        return -1;
    }
    public static void main(String[] args) {
        int key = 10;
        int arr[] = {2,4,6,8,10,12,14,16};

        int index = Binarysearch(key,arr,0,arr.length);

        System.out.print("Found on index : " + index);
    }
}
