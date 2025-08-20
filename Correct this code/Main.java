import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] grid = new String[9];
        for (int i = 0; i < 9; i++) {
            grid[i] = sc.nextLine();
        }

        HashMap<Character, String> hm = new HashMap<>();
        hm.put('A', "111111000110001100011111110001100011000110001");
        hm.put('B', "111111000110001100011111110001100011000111111");
        hm.put('C', "111111000010000100001000010000100001000011111");
        hm.put('D', "111111000110001100011000110001100011000111111");
        hm.put('E', "111111000010000100001111110000100001000011111");
        hm.put('F', "111111000010000100001111110000100001000010000");
        hm.put('G', "111111000010000100001011110001100011000111111");
        hm.put('H', "100011000110001100011111110001100011000110001");
        hm.put('I', "111110010000100001000010000100001000010011111");
        hm.put('J', "111110000100001000011000110001100011000111111");
        hm.put('K', "100011001010100110001111110001100011000110001");
        hm.put('L', "100001000010000100001000010000100001000011111");
        hm.put('M', "111111010110101101011010110001100011000110001");
        hm.put('N', "100011100110101100111000110001100011000110001");
        hm.put('O', "111111000110001100011000110001100011000111111");
        hm.put('P', "111111000110001100011111110000100001000010000");
        hm.put('Q', "111111000110001100011010110001100111000111111");
        hm.put('R', "111111000110001100011111111000101001001010001");
        hm.put('S', "111111000010000100001111100001000010000111111");
        hm.put('T', "111110010000100001000010000100001000010000100");
        hm.put('U', "100011000110001100011000110001100011000111111");
        hm.put('V', "100011000110001100011000110001100010101000100");
        hm.put('W', "100011000110001100011010110101101011010111111");
        hm.put('X', "100010000001010000000010000000010100000010001");
        hm.put('Y', "100011000110001100011111100001000010000111111");
        hm.put('Z', "111110000000010000000010000000010000000011111");

        StringBuilder result = new StringBuilder();

        int columns = grid[0].length();
        int currentCol = 0;

        while (currentCol < columns) {
            boolean isPadding = true;
            for (int i = 0; i < 9; i++) {
                if (grid[i].charAt(currentCol) == '1') {
                    isPadding = false;
                    break;
                }
            }

            if (isPadding) {
                currentCol++;
                continue;
            }

            StringBuilder charBlock = new StringBuilder();
            for (int i = 0; i < 9; i++) {
                charBlock.append(grid[i], currentCol, currentCol + 5);
            }

            for (Map.Entry<Character, String> entry : hm.entrySet()) {
                if (entry.getValue().equals(charBlock.toString())) {
                    result.append(entry.getKey());
                    break;
                }
            }

            currentCol += 5;

            while (currentCol < columns) {
                boolean nextPadding = true;
                for (int i = 0; i < 9; i++) {
                    if (grid[i].charAt(currentCol) == '1') {
                        nextPadding = false;
                        break;
                    }
                }
                if (!nextPadding) break;
                currentCol++;
            }
        }

        System.out.print(result.toString());
    }
}
