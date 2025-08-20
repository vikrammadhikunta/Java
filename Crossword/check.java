import java.util.*;

public class check {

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

    public static void removeWordDown(String word, int row, int col, char[][] matrix) {
        for (int i = 0; i < word.length(); i++) {
            matrix[row + i][col] = '-';
        }
    }

    public static void removeWordAcross(String word, int row, int col, char[][] matrix) {
        for (int i = 0; i < word.length(); i++) {
            matrix[row][col + i] = '-';
        }
    }

    private static boolean hasHorizontalConflict(int row, int col, String newWord, char[][] matrix) {
        for (int i = 0; i < newWord.length(); i++) {
            if (matrix[row][col + i] != '-' && matrix[row][col + i] != newWord.charAt(i)) {
                return true;
            }
        }
        return false;
    }

    private static boolean hasVerticalConflict(int row, int col, String newWord, char[][] matrix) {
        for (int i = 0; i < newWord.length(); i++) {
            if (matrix[row + i][col] != '-' && matrix[row + i][col] != newWord.charAt(i)) {
                return true;
            }
        }
        return false;
    }

    public static void check(List<Word> wordList, String oldWord, int i, int row, int col, char[][] matrix, Set<String> placedWords) {
        for (int j = i + 1; j < wordList.size(); j++) {
            String newWord = wordList.get(j).word;

            if (placedWords.contains(newWord)) {
                continue;
            }

            boolean placed = false;

            // Check vertical placement
            for (int k = 0; k < oldWord.length(); k++) {
                for (int l = 0; l < newWord.length(); l++) {
                    if (oldWord.charAt(k) == newWord.charAt(l)) {
                        if (row - l >= 0 && row - l + newWord.length() <= matrix.length && col + k < matrix[0].length) {
                            if (canPlaceWordVertically(newWord, row - l, col + k, matrix)) {
                                placeWordDown(newWord, row - l, col + k, matrix);
                                if (!hasHorizontalConflict(row - l, col + k, newWord, matrix)) {
                                    placedWords.add(newWord);
                                    placed = true;
                                    break;
                                }
                                removeWordDown(newWord, row - l, col + k, matrix);
                            }
                        }
                    }
                }
                if (placed) break;
            }

            // Check horizontal placement
            if (!placed) {
                for (int k = 0; k < oldWord.length(); k++) {
                    for (int l = 0; l < newWord.length(); l++) {
                        if (oldWord.charAt(k) == newWord.charAt(l)) {
                            if (col - l >= 0 && col - l + newWord.length() <= matrix[0].length && row + k < matrix.length) {
                                if (canPlaceWordHorizontally(newWord, row + k, col - l, matrix)) {
                                    placeWordAcross(newWord, row + k, col - l, matrix);
                                    if (!hasVerticalConflict(row + k, col - l, newWord, matrix)) {
                                        placedWords.add(newWord);
                                        placed = true;
                                        break;
                                    }
                                    removeWordAcross(newWord, row + k, col - l, matrix);
                                }
                            }
                        }
                    }
                    if (placed) break;
                }
            }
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
