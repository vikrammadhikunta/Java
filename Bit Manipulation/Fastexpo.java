public class FastExpo {
    
    public static void main(String[] args){
        int a = 2;//
        int n = 3;//011
        int ans = 1;
        while(n>0){
           if((n & 1) == 1){
              ans = ans *a;
           }
           else{
             ans = ans*1;
           }
           a = a*a;
           n=n>>1;
        }
        System.out.println(ans);
    }
}
