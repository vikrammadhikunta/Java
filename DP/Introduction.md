# Interactive Guide to Dynamic Programming (DP)

Welcome! This guide will help you understand the basics of Dynamic Programming (DP) in an easy and interactive way.

---

## 🧐 What is Dynamic Programming?

Dynamic Programming is an optimization technique used to solve problems by breaking them down into simpler subproblems. It is especially useful when these subproblems overlap and the solution to the main problem depends on the solutions to its subproblems.

---

## 🔍 How to Identify DP Problems

Ask yourself:
- **Does the problem ask for the best/optimal solution?**
- **Are there choices or decisions at each step?**
- **Can the problem be broken into smaller, similar subproblems?**

If you answered **yes** to these, DP might be the right approach!

---

## 🗝️ Key Properties of DP

- **Overlapping Subproblems:**  
    The same subproblems are solved multiple times.

- **Optimal Substructure:**  
    The optimal solution can be built from optimal solutions of its subproblems.

---

## 🛠️ Approaches to DP

### 1. Memoization (Top-Down)
- Use recursion.
- Store results of subproblems (usually in a map or array).
- Avoids redundant calculations.

**Example:**
```java
int fib(int n, int[] memo) {
        if (n <= 1) return n;
        if (memo[n] != 0) return memo[n];
        memo[n] = fib(n-1, memo) + fib(n-2, memo);
        return memo[n];
}
```

### 2. Tabulation (Bottom-Up)
- Use iteration.
- Solve all subproblems first, then build up to the solution.
- Usually involves filling up a table (array).

**Example:**
```java
int fib(int n) {
        int[] dp = new int[n+1];
        dp[0] = 0; dp[1] = 1;
        for (int i = 2; i <= n; i++)
                dp[i] = dp[i-1] + dp[i-2];
        return dp[n];
}
```

## 🌟 7 Essential Dynamic Programming Concepts

Here are seven fundamental DP problems and concepts you should know:

- **Fibonacci Sequence:**  
    Classic example to introduce DP, demonstrating overlapping subproblems.

- **0-1 Knapsack Problem:**  
    Select items with given weights and values to maximize value without exceeding capacity.

- **Unbounded Knapsack:**  
    Similar to 0-1 Knapsack, but you can use each item unlimited times.

- **Longest Common Subsequence (LCS):**  
    Find the longest subsequence common to two sequences.

- **Kadane's Algorithm:**  
    Efficiently finds the maximum sum subarray in a 1D array.

- **Catalan Numbers:**  
    Count various combinatorial structures, such as valid parenthesis expressions.

- **DP on Grids (2D Arrays):**  
    Solve problems involving movement or paths in a grid, like unique paths or minimum path sum.

---

Happy Coding! 🚀
