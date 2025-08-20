public class Spiral {
    
    public static void main(String[] args) {
        int arr[][] = {{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};

        int startrow = 0;
        int startcol = 0;
        int endrow = arr.length - 1;
        int endcol = arr[0].length -  1;

        while (startrow <= endrow && startcol <= endcol) {
           for (int i = startcol;i < endcol;i++) {
                  System.out.print(arr[startrow][i]+",");
                }
                
                for ( int i=startrow; i < endrow; i++) {
                    System.out.print(arr[i][endcol]+",");
                }
                
                for ( int i=endcol; i > startcol; i--) {
                    System.out.print(arr[endrow][i]+",");
                }
                for (int i = endrow; i > startrow; i--) {
                    System.out.print(arr[i][startcol]+",");
                }
            startrow++;
            endcol--;
            endrow--;
            startcol++;
        }
    }
}
