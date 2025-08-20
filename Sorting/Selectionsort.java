public class Selectionsort {
    
    public static void main(String[] args) {
        int a[] = {4,1,3,9,7};
        // int min = 0;

        for(int i=0;i<a.length;i++){
           int  min  = i ;
            for(int j=i+1;j<a.length;j++){

                if(a[min] > a[j]){
                    int temp = a[min];
                    a[min] = a[j];
                    a[j] = temp;
                }

            }
        }

        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i]+",");
        }
    }
}
