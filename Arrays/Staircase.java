public class Staircase {
    public static void main(String[] args) {
        int a[][] = {{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
        int key = 14;
        int startrow = 0;
        int endcol = a[0].length - 1;
        int startcol = 0;
        int endrow = a.length - 1;
        while(startrow <= endrow &&  endcol >= startcol){
              if(a[startrow][endcol] == key){
                    System.out.print("("+startrow+"," +endcol+")");
                    return;
              }

              else if(a[startrow][endcol] > key){
                    endcol--;
              }
              else{
                  startrow++;
              }

        }
    }
}
