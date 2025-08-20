public class Largest {
    public static void main(String[] args) {
        
        int arr[] = {1,2,6,3,5};
        int Largest = Integer.MIN_VALUE; 

        for(int i=0;i<arr.length;i++){
            if(Largest  < arr[i]){
                Largest = arr[i];
            }
        }
        System.out.print("Largest Number in an Array:- "+ Largest);
    }
}
