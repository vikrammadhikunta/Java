public class PrefixMaxsum {

    public static void prefix(int arr[],int prefix[]){
        int sum = 0;
        // prefix[0] = 0;
        for(int i=0;i<arr.length;i++){
            sum += arr[i];
            prefix[i] = sum;
        }
    }

    public static void main(String[] args) {
        int arr[] = {2,4,6,8,10};
        int prefix[] = new int[arr.length];
        int largest = Integer.MIN_VALUE;
        int sum = 0;
        prefix(arr, prefix);
        
        for(int i=0;i<arr.length;i++){
            for(int j = i+1;j<arr.length;j++){
                if(i == 0){
                    if(largest < prefix[j] ){
                        largest = prefix[j];
                    }
                }
                else{
                     if(largest < (prefix[j] - prefix[i-1])){
                        largest = prefix[j] - prefix[i-1];
                    }
                }
            }
         
        }
        System.out.println("Maximum Subarray sum is "+ largest);
    }
}
