public class Quicksort {
    

    public static void quicksort(int arr[],int si, int ei){
        if(si >= ei){
            return;
        }
        int pivot = partition(arr,si,ei);
        quicksort(arr, si, pivot -1);
        quicksort(arr, pivot + 1, ei);
    }
    public static int partition(int arr[],int si,int ei){
        int i = si - 1;
        int pivot = arr[ei];

        for(int j = si ; j < ei ;j++){

            if(arr[j] <= pivot){               
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

                 i++;
                int temp = pivot;
                arr[ei] = arr[i];
                arr[i] = temp;

           return i;
    }

   
    public static void main(String[] args) {

        
        
    }
}
