public class Linearsearch {
    public static int Linearsearch(int key,int arr[]){
        int index = 0;
        for(int i=0;i<arr.length;i++){
            if(arr[i] == key){
                index = i;
            }
        }
        return index;
    }
    public static void main(String[] args) {
        
        int key = 10;
        int arr[] = {2,4,6,8,10,12,14,16};

        int index = Linearsearch(key,arr);

        System.out.print("Found on index : " + index);
    }
}