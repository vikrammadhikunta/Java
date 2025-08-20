public class Reverse {
    public static void swap(int arr[],int a,int b){
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }
    public static void main(String[] args) {
        int arr[] = {2,4,6,8,10,12,14,16};
        int start = 0;
        int end = arr.length - 1;
        int mid = (start + end)/2;
        while(start <= mid){
            swap(arr,start,end);
            start++;
            end--;
        }
    for(int i=0;i<arr.length;i++){
        System.out.print(arr[i] + " ");
    }
    }
}
