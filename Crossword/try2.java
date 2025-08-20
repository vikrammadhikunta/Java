import java.util.*;

public class try2 {

    static class Word {
        String word;
        String meaning;

        Word(String word, String meaning) {
            this.word = word;
            this.meaning = meaning;
        }
    }

    private static int horizontalWordsCount = 0;
    private static int verticalWordsCount = 0;

    public static void main(String[] args) {
        List<Word> wordList = Arrays.asList(
            new Word("QUEUE", "A data structure that follows FIFO"),
            new Word("SORTING", "The process of arranging elements"),
            new Word("SETS", "A collection of unique elements"),
            new Word("DEQUE", "A double-ended queue"),
            new Word("CHAR", "A character data type"),
            new Word("STACK", "A data structure that follows LIFO"),
            new Word("TREE", "A hierarchical data structure"),
            new Word("GREEDY", "An algorithm that makes local optimal choices"),
            new Word("ARRAY", "A collection of elements identified by index"),
            new Word("RECURSION", "A function that calls itself")
        );

        Collections.shuffle(wordList);

        char[][] matrix = new char[12][12]; // Grid size
        init(matrix);

        placeWordsOnGrid(wordList, matrix);

        System.out.println("Final Matrix:");
        print(matrix);

        generateClues(wordList, matrix);
    }

    public static void init(char[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            Arrays.fill(matrix[i], '-');
        }
    }

    public static void print(char[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void placeWordsOnGrid(List<Word> wordList, char[][] matrix) {
        for (Word word : wordList) {
            boolean placed = false;
            int attempts = 0;
            Random random = new Random();
            while (!placed && attempts < 100) {
                boolean horizontal = random.nextBoolean();
                int row = random.nextInt(matrix.length);
                int col = random.nextInt(matrix[0].length);

                if (horizontal) {
                    if (canPlaceWordHorizontally(word.word, row, col, matrix)) {
                        placeWordAcross(word.word, row, col, matrix);
                        horizontalWordsCount++;
                        placed = true;
                    }
                } else {
                    if (canPlaceWordVertically(word.word, row, col, matrix)) {
                        placeWordDown(word.word, row, col, matrix);
                        verticalWordsCount++;
                        placed = true;
                    }
                }
                attempts++;
            }
        }
    }

    public static boolean canPlaceWordHorizontally(String word, int row, int col, char[][] matrix) {
        if (col + word.length() > matrix[0].length) return false;

        // Check if the word can fit in the horizontal position
        for (int i = 0; i < word.length(); i++) {
            if (matrix[row][col + i] != '-' && matrix[row][col + i] != word.charAt(i)) {
                return false;
            }
        }

        // Check intersections with vertical words
        for (int i = 0; i < word.length(); i++) {
            int intersectRow = row;
            int intersectCol = col + i;
            if (matrix[intersectRow][intersectCol] != '-' && matrix[intersectRow][intersectCol] != word.charAt(i)) {
                return false;
            }
        }

        // Check boundaries
        if (col > 0 && matrix[row][col - 1] != '-') return false;
        if (col + word.length() < matrix[0].length && matrix[row][col + word.length()] != '-') return false;

        return true;
    }

    public static boolean canPlaceWordVertically(String word, int row, int col, char[][] matrix) {
        if (row + word.length() > matrix.length) return false;

        // Check if the word can fit in the vertical position
        for (int i = 0; i < word.length(); i++) {
            if (matrix[row + i][col] != '-' && matrix[row + i][col] != word.charAt(i)) {
                return false;
            }
        }

        // Check intersections with horizontal words
        for (int i = 0; i < word.length(); i++) {
            int intersectRow = row + i;
            int intersectCol = col;
            if (matrix[intersectRow][intersectCol] != '-' && matrix[intersectRow][intersectCol] != word.charAt(i)) {
                return false;
            }
        }

        // Check boundaries
        if (row > 0 && matrix[row - 1][col] != '-') return false;
        if (row + word.length() < matrix.length && matrix[row + word.length()][col] != '-') return false;

        return true;
    }

    public static void placeWordDown(String word, int row, int col, char[][] matrix) {
        for (int i = 0; i < word.length(); i++) {
            matrix[row + i][col] = word.charAt(i);
        }
    }

    public static void placeWordAcross(String word, int row, int col, char[][] matrix) {
        for (int i = 0; i < word.length(); i++) {
            matrix[row][col + i] = word.charAt(i);
        }
    }

    public static void generateClues(List<Word> wordList, char[][] matrix) {
        System.out.println("Across Clues:");
        for (Word wordObj : wordList) {
            if (isWordPlacedHorizontally(wordObj.word, matrix)) {
                System.out.println(wordObj.word + ": " + wordObj.meaning);
            }
        }

        System.out.println("Down Clues:");
        for (Word wordObj : wordList) {
            if (isWordPlacedVertically(wordObj.word, matrix)) {
                System.out.println(wordObj.word + ": " + wordObj.meaning);
            }
        }
    }

    public static boolean isWordPlacedHorizontally(String word, char[][] matrix) {
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[0].length - word.length() + 1; col++) {
                boolean match = true;
                for (int i = 0; i < word.length(); i++) {
                    if (matrix[row][col + i] != word.charAt(i)) {
                        match = false;
                        break;
                    }
                }
                if (match) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isWordPlacedVertically(String word, char[][] matrix) {
        for (int row = 0; row < matrix.length - word.length() + 1; row++) {
            for (int col = 0; col < matrix[0].length; col++) {
                boolean match = true;
                for (int i = 0; i < word.length(); i++) {
                    if (matrix[row + i][col] != word.charAt(i)) {
                        match = false;
                        break;
                    }
                }
                if (match) {
                    return true;
                }
            }
        }
        return false;
    }
}
