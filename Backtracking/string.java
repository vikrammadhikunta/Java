public class string {

    public static void subset(String ch, int i,String old) {
        if(i == ch.length()){
            System.out.println(old);
            return;
        }
        char c = ch.charAt(i);
        subset(ch, i + 1, old + c);
        subset(ch, i + 1, old);
    }
    public static void main(String[] args) {
        String ch = "abc";
        String  old = "";

        subset(ch, 0, old);
    }
}
