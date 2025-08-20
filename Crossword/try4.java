import java.util.*;

public class try4 {

    static class Word {
        String word;
        String clue;

        public Word(String word, String clue) {
            this.word = word;
            this.clue = clue;
        }

        public int getLength() {
            return word.length();
        }
    }

    public static boolean canPlaceWordHorizontally(String word, int row, int col, char[][] matrix) {
        if (col + word.length() > matrix[0].length) return false;

        for (int i = 0; i < word.length(); i++) {
            if (matrix[row][col + i] != '-' && matrix[row][col + i] != word.charAt(i)) {
                return false;
            }
        }

        if (col > 0 && matrix[row][col - 1] != '-') return false;
        if (col + word.length() < matrix[0].length && matrix[row][col + word.length()] != '-') return false;

        return true;
    }

    public static boolean canPlaceWordVertically(String word, int row, int col, char[][] matrix) {
        if (row + word.length() > matrix.length) return false;

        for (int i = 0; i < word.length(); i++) {
            if (matrix[row + i][col] != '-' && matrix[row + i][col] != word.charAt(i)) {
                return false;
            }
        }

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

    public static void init(char[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] = '-'; // Initialize with '-' characters
            }
        }
    }

    public static void check(List<Word> wordList, String oldWord, int i, int row, int col, char[][] matrix, Set<String> placedWords) {
        for (int j = i + 1; j < wordList.size(); j++) {
            String newWord = wordList.get(j).word;

            if (placedWords.contains(newWord)) {
                continue;
            }

            boolean placed = false;

            // Check for horizontal intersection
            for (int k = 0; k < oldWord.length(); k++) {
                for (int l = 0; l < newWord.length(); l++) {
                    if (oldWord.charAt(k) == newWord.charAt(l)) {
                        int newRow = row - l;
                        int newCol = col + k;
                        if (newRow >= 0 && newRow + newWord.length() <= matrix.length && newCol < matrix[0].length) {
                            if (canPlaceWordVertically(newWord, newRow, newCol, matrix)) {
                                placeWordDown(newWord, newRow, newCol, matrix);

                                if (!hasHorizontalConflict(newRow, newCol, newWord, matrix)) {
                                    placedWords.add(newWord);
                                    placed = true;
                                    break;
                                }
                                removeWordDown(newWord, newRow, newCol, matrix);
                            }
                        }
                    }
                }
                if (placed) break;
            }

            if (placed) continue;

            // Check for vertical intersection
            for (int k = 0; k < oldWord.length(); k++) {
                for (int l = 0; l < newWord.length(); l++) {
                    if (oldWord.charAt(k) == newWord.charAt(l)) {
                        int newRow = row + k;
                        int newCol = col - l;
                        if (newCol >= 0 && newCol + newWord.length() <= matrix[0].length && newRow < matrix.length) {
                            if (canPlaceWordHorizontally(newWord, newRow, newCol, matrix)) {
                                placeWordAcross(newWord, newRow, newCol, matrix);

                                if (!hasVerticalConflict(newRow, newCol, newWord, matrix)) {
                                    placedWords.add(newWord);
                                    placed = true;
                                    break;
                                }
                                removeWordAcross(newWord, newRow, newCol, matrix);
                            }
                        }
                    }
                }
                if (placed) break;
            }
        }
    }

    private static boolean hasHorizontalConflict(int row, int col, String newWord, char[][] matrix) {
        if (col + newWord.length() > matrix[0].length) return true;
        for (int i = 0; i < newWord.length(); i++) {
            if (matrix[row][col + i] != '-' && matrix[row][col + i] != newWord.charAt(i)) {
                return true;
            }
        }
        return false;
    }

    private static boolean hasVerticalConflict(int row, int col, String newWord, char[][] matrix) {
        if (row + newWord.length() > matrix.length) return true;
        for (int i = 0; i < newWord.length(); i++) {
            if (matrix[row + i][col] != '-' && matrix[row + i][col] != newWord.charAt(i)) {
                return true;
            }
        }
        return false;
    }

    private static void removeWordDown(String word, int row, int col, char[][] matrix) {
        for (int i = 0; i < word.length(); i++) {
            matrix[row + i][col] = '-';
        }
    }

    private static void removeWordAcross(String word, int row, int col, char[][] matrix) {
        for (int i = 0; i < word.length(); i++) {
            matrix[row][col + i] = '-';
        }
    }

    public static void main(String[] args) {
        Random random = new Random();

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

        // Sort words by length in descending order
        Collections.sort(wordList, (w1, w2) -> Integer.compare(w2.getLength(), w1.getLength()));

        char[][] matrix = new char[11][11];
        init(matrix);

        Set<String> placedWords = new HashSet<>();

        for (int i = 0; i < wordList.size(); i++) {
            boolean placed = false;
            int attempts = 0;

            while (!placed && attempts < 100) {
                boolean horizontal = random.nextBoolean();
                int row = random.nextInt(matrix.length);
                int col = random.nextInt(matrix[0].length);

                String word = wordList.get(i).word;

                if (placedWords.contains(word)) {
                    break;
                }

                if (horizontal) {
                    if (canPlaceWordHorizontally(word, row, col, matrix)) {
                        placeWordAcross(word, row, col, matrix);
                        check(wordList, word, i, row, col, matrix, placedWords);
                        placedWords.add(word);
                        placed = true;
                    }
                } else {
                    if (canPlaceWordVertically(word, row, col, matrix)) {
                        placeWordDown(word, row, col, matrix);
                        check(wordList, word, i, row, col, matrix, placedWords);
                        placedWords.add(word);
                        placed = true;
                    }
                }
                attempts++;
            }
        }

        System.out.println("Final Crossword Grid:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("\nWords placed in the crossword:");
        for (String word : placedWords) {
            System.out.println(word);
        }
    }
}
