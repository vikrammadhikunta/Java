public class setIthBit {
    public static void main(String[] args) {
        int a=5;//101
        int i = 1;//001
        int c = 1 << i;//010
            a = c | a;//111

            System.out.print(a);

        // if((c | 1) == 1){
        //     System.out.print("Get ith Bit " + 1);
        // }
        // else{
        //     System.out.print("Get ith Bit " + 0);
        // }
    }
}
