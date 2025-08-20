import java.util.*;

// Word class to hold each word and its clue
class Word {
    String word;
    String clue;

    public Word(String word, String clue) {
        this.word = word;
        this.clue = clue;
    }

    public String getWord() {
        return word;
    }

    public String getClue() {
        return clue;
    }
}

public class CrosswordPuzzleGenerator {
    private final int gridSize = 15; // Grid size, can be adjusted
    private char[][] grid;
    private List<Word> wordList;
    private Set<String> placedWords = new HashSet<>(); // To track placed words
    private Random random = new Random(); // For randomness

    public CrosswordPuzzleGenerator(List<Word> wordList) {
        this.grid = new char[gridSize][gridSize];
        this.wordList = new ArrayList<>(wordList);

        // Initialize the grid with empty spaces
        for (int i = 0; i < gridSize; i++) {
            Arrays.fill(grid[i], ' ');
        }

        // Sort word list by word length in descending order to place longer words first
        this.wordList.sort((a, b) -> Integer.compare(b.getWord().length(), a.getWord().length()));
    }

    // Function to check if a word can be placed horizontally
    private boolean canPlaceHorizontally(String word, int row, int col, boolean requireIntersection) {
        if (col + word.length() > gridSize) return false;

        boolean intersects = false;
        for (int i = 0; i < word.length(); i++) {
            char existingChar = grid[row][col + i];

            // Check for conflicts with existing letters
            if (existingChar != ' ' && existingChar != word.charAt(i)) {
                return false;
            }

            // Check if it intersects with an existing word (only after first word)
            if (existingChar == word.charAt(i)) {
                intersects = true;
            }
        }
        return !requireIntersection || intersects;
    }

    // Function to check if a word can be placed vertically
    private boolean canPlaceVertically(String word, int row, int col, boolean requireIntersection) {
        if (row + word.length() > gridSize) return false;

        boolean intersects = false;
        for (int i = 0; i < word.length(); i++) {
            char existingChar = grid[row + i][col];

            // Check for conflicts with existing letters
            if (existingChar != ' ' && existingChar != word.charAt(i)) {
                return false;
            }

            // Check if it intersects with an existing word (only after first word)
            if (existingChar == word.charAt(i)) {
                intersects = true;
            }
        }
        return !requireIntersection || intersects;
    }

    // Function to place a word horizontally
    private void placeHorizontally(String word, int row, int col) {
        for (int i = 0; i < word.length(); i++) {
            grid[row][col + i] = word.charAt(i);
        }
        placedWords.add(word); // Track placed words
    }

    // Function to place a word vertically
    private void placeVertically(String word, int row, int col) {
        for (int i = 0; i < word.length(); i++) {
            grid[row + i][col] = word.charAt(i);
        }
        placedWords.add(word); // Track placed words
    }

    // Recursive backtracking algorithm to place words
    private boolean placeWords(int index) {
        if (index == wordList.size()) return true; // All words placed

        Word word = wordList.get(index);
        String wordStr = word.getWord();

        // For the first word, no intersection is required
        boolean requireIntersection = index != 0;

        // Shuffle the rows and columns for randomness
        List<Integer> rowList = new ArrayList<>();
        List<Integer> colList = new ArrayList<>();
        for (int i = 0; i < gridSize; i++) {
            rowList.add(i);
            colList.add(i);
        }
        Collections.shuffle(rowList, random);
        Collections.shuffle(colList, random);

        // Try placing the word randomly in either horizontal or vertical position
        for (int row : rowList) {
            for (int col : colList) {
                // Randomly decide whether to place horizontally or vertically
                boolean placeHorizontal = random.nextBoolean();
                if (placeHorizontal && canPlaceHorizontally(wordStr, row, col, requireIntersection)) {
                    placeHorizontally(wordStr, row, col);
                    if (placeWords(index + 1)) return true; // Continue with the next word
                    removeHorizontally(wordStr, row, col); // Backtrack if it fails
                }

                if (!placeHorizontal && canPlaceVertically(wordStr, row, col, requireIntersection)) {
                    placeVertically(wordStr, row, col);
                    if (placeWords(index + 1)) return true; // Continue with the next word
                    removeVertically(wordStr, row, col); // Backtrack if it fails
                }
            }
        }
        return false; // No valid placement found, backtrack
    }

    // Function to remove a word horizontally (used for backtracking)
    private void removeHorizontally(String word, int row, int col) {
        for (int i = 0; i < word.length(); i++) {
            grid[row][col + i] = ' ';
        }
        placedWords.remove(word);
    }

    // Function to remove a word vertically (used for backtracking)
    private void removeVertically(String word, int row, int col) {
        for (int i = 0; i < word.length(); i++) {
            grid[row + i][col] = ' ';
        }
        placedWords.remove(word);
    }

    // Generate the puzzle
    public boolean generatePuzzle() {
        // Shuffle the word list to place words in a different order every time
        Collections.shuffle(wordList, random);
        return placeWords(0);
    }

    // Display the crossword grid
    public void displayGrid() {
        for (int i = 0; i < gridSize; i++) {
            for (int j = 0; j < gridSize; j++) {
                System.out.print(grid[i][j] == ' ' ? "." : grid[i][j]); // Empty spaces as dots
                System.out.print(" ");
            }
            System.out.println();
        }
    }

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

        CrosswordPuzzleGenerator generator = new CrosswordPuzzleGenerator(wordList);
        if (generator.generatePuzzle()) {
            System.out.println("Crossword puzzle generated successfully:");
            generator.displayGrid();
        } else {
            System.out.println("Failed to generate crossword puzzle.");
        }
    }
}
