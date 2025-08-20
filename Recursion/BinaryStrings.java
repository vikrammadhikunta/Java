public class BinaryStrings {
    public static void consecutiveones(int n,int lastPlace, String str){
        if(n == 0){
            System.out.println(str);
            return;
        }
        consecutiveones(n-1,0, str + "0");

        if(lastPlace == 0){
            // consecutiveones(n-1,0, str + "0");
            consecutiveones(n-1,1, str + "1");
        }
        
    }
    public static void main(String[] args) {
      consecutiveones(3, 0,"");   
    }
}
