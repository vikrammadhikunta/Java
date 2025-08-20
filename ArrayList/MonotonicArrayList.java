public class MonotonicArrayList {
    public static void main(String[] args) {
        int a[] = {6,5,4,4};
	    
	    int si = 0;
	    int ei = a.length - 1;

        int sum = a[si] + a[ei];

        int mid = (si + ei)/2;

        boolean check = false;

        while(si <= ei){
            if(si == ei && a[mid] == sum){
                check = true;
            }
            else if(a[si] + a[ei] == sum){
                check = true;
                si++;
                ei--;
            }
            
        }

         
        System.out.println(check);

    }
}
