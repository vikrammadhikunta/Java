import java.util.*;

public class Main {
    public static void init(char Matrix[][]) {
        for (int i = 0; i < Matrix.length; i++) {
            for (int j = 0; j < Matrix[0].length; j++) {
                Matrix[i][j] = '-';
            }
        }
    }

    public static void print(char Matrix[][]) {
        for (int i = 0; i < Matrix.length; i++) {
            for (int j = 0; j < Matrix[0].length; j++) {
                System.out.print(Matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void solution(String words[], char arr[][], int indx) {
        if (indx == words.length-1) {
            print(arr);
            return;
        }
        String word = words[indx];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                if (arr[i][j] == '-' || arr[i][j] == word.charAt(0)) {
                    if (checkhr(arr, word, i, j)) {
                        boolean placed[] = placeWordhr(arr, word, i, j);
                        solution(words, arr, indx + 1);
                        unplaceWordhr(arr, placed, i, j);
                    }
                    if (checkvr(arr, word, i, j)) {
                        boolean placed[] = placeWordvr(arr, word, i, j);
                        solution(words, arr, indx + 1);
                        unplaceWordvr(arr, placed, i, j);
                    }
                }
            }
        }
    }

    public static boolean checkhr(char arr[][], String word, int i, int j) {
        if (j - 1 >= 0 && arr[i][j - 1] != '+') {
            return false;
        } else if (j + word.length() < arr[0].length && arr[i][j + word.length()] != '+') {
            return false;
        }

        for (int j2 = 0; j2 < word.length(); j2++) {
            if (j + j2 > arr[0].length - 1) {
                return false;
            }
            if (arr[i][j + j2] == '-' || arr[i][j + j2] == word.charAt(j2)) {
                continue;
            } else {
                return false;
            }
        }
        return true;
    }

    public static boolean checkvr(char arr[][], String word, int i, int j) {
        if (i - 1 >= 0 && arr[i - 1][j] != '+') {
            return false;
        } else if (i + word.length() < arr.length && arr[i + word.length()][j] != '+') {
            return false;
        }

        for (int j2 = 0; j2 < word.length(); j2++) {
            if (i + j2 > arr.length - 1) {
                return false;
            }
            if (arr[i + j2][j] == '-' || arr[i + j2][j] == word.charAt(j2)) {
                continue;
            } else {
                return false;
            }
        }
        return true;
    }

    public static boolean[] placeWordhr(char arr[][], String word, int i, int j) {
        boolean placed[] = new boolean[word.length()];
        if (j > 0) {
            arr[i][j - 1] = '+';
        }
        for (int k = 0; k < word.length(); k++) {
            if (arr[i][j + k] == '-') {
                arr[i][j + k] = word.charAt(k);
                placed[k] = true;
            }
        }

        if (j + word.length() < arr[0].length) {
            arr[i][j + word.length()] = '+';
        }
        return placed;
    }

    public static boolean[] placeWordvr(char arr[][], String word, int i, int j) {
        boolean placed[] = new boolean[word.length()];
        if (i > 0) {
            arr[i - 1][j] = '+';
        }
        for (int k = 0; k < word.length(); k++) {
            if (arr[i + k][j] == '-') {
                arr[i + k][j] = word.charAt(k);
                placed[k] = true;
            }
        }

        if (i + word.length() < arr.length) {
            arr[i + word.length()][j] = '+';
        }
        return placed;
    }

    public static void unplaceWordhr(char arr[][], boolean placed[], int i, int j) {
        if (j > 0) {
            arr[i][j - 1] = '-';
        }
        if (j + placed.length < arr[0].length) {
            arr[i][j + placed.length] = '-';
        }
        for (int k = 0; k < placed.length; k++) {
            if (placed[k]) {
                arr[i][j + k] = '-';
            }
        }
    }

    public static void unplaceWordvr(char arr[][], boolean placed[], int i, int j) {
        if (i > 0) {
            arr[i - 1][j] = '-';
        }
        if (i + placed.length < arr.length) {
            arr[i + placed.length][j] = '-';
        }
        for (int k = 0; k < placed.length; k++) {
            if (placed[k]) {
                arr[i + k][j] = '-';
            }
        }
    }

    public static void main(String[] args) {
        HashMap<String, String> hashMap = new HashMap<>();

        hashMap.put("queue", " A ______ is like a line waiting to purchase tickets, where the first person in line is the first person served.");
        hashMap.put("sorting", "_______ is the process of arranging data into a meaningful order.");
        hashMap.put("sets", " _______ are a collection of distinct elements.");
        hashMap.put("dequeue", "which data structure If you need to remove or add elements to the ends of a linear sequence?");
        hashMap.put("char", "______ data type used for the storage of letters in C++?");
        hashMap.put("stack", "Which data structure follows the LIFO property?");
        hashMap.put("tree", "A —— data structure is a hierarchical structure that is used to represent and organize data in a way that is easy to navigate and search.");
        hashMap.put("greedy", " _______ is an approach for solving a problem by selecting the best option available at the moment.");
        hashMap.put("array", "_____ is a collection of elements that can be individually referenced by using an index to a unique identifier.");
        hashMap.put("recursion", "A ______ function solves a particular problem by calling a copy of itself.");

        int size = 12;
        char matrix[][] = new char[size][size];
        String word[] = { "queue", "sorting", "sets", "dequeue", "char", "stack", "greedy", "array", "recursion" };
        init(matrix);
        solution(word, matrix, 0);
        print(matrix);
    }
}
