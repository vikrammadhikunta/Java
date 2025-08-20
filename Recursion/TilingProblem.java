public class TilingProblem {
    public static int TilingProblem(int n){
        // int ways = 0;
        // if(n == 0){
        //     // System.out.println("The no of ways : 1");
        //     return 1;
        // }
        
        if( n == 1 || n == 0){
            // System.out.println("The no of ways : "+n);
            return 1;
        }
        int vertical = TilingProblem(n-1);
        int horizontal = TilingProblem(n-2);
        int ways =  vertical + horizontal;
        return ways;
    }
    public static void main(String[] args) {
        
        int n = 4;
        int ways = TilingProblem(n);
        System.out.println(ways);
    }
}