public class Innercompresion {

   public static void main(String[] args) {
      String str = "aaabbcccdd";
      Integer k = 0;
      StringBuilder sb = new StringBuilder("");
      for (int i = 0; i < str.length(); i++) {
         Character ch = str.charAt(i);
         sb.append(ch);
         while (str.charAt(i) == str.charAt(i + 1) && i < str.length() - 1) {
            k++;
            i++;
         }
         sb.append(k);
      }
      System.out.println(sb);
   }

}
