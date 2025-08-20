public class Maxsubarraysum{
    public static void main(String[] args) {
        int arr[] = {2,4,6,8,10};

        int largest = Integer.MIN_VALUE;
        
        for(int i=0;i<arr.length;i++){
            for(int j = i+1;j<arr.length;j++){
                System.out.print("(");
                int sum = 0;
                for(int k=i;k<=j;k++){
                  System.out.print(arr[k]+",");
                  sum = sum + arr[k];
                }
                if(largest < sum){
                    largest = sum;
                }
                System.out.print(")");
            }
            System.out.println();
        }
        System.out.println("Maximum Subarray sum is "+ largest);
    }
}