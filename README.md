# IUW Palindrome Studio

**Palindrome Checker — SEUSL Self-made Stack Studio** is a desktop Java Swing and `Graphics2D` application designed to check palindromes using a custom primitive array-based LIFO stack (`CharStack`) and visualize `PUSH`, `POP`, and character comparison steps in real time.

## Student & Project Details

- **Student Name:** Induru Udakara Wanninayaka
- **Registration Number:** SEU/IS/23/ICT/047
- **Degree:** Bachelor of Information and Communication Technology (BICT)
- **Department / University:** Department of ICT, Faculty of Technology, South Eastern University of Sri Lanka (SEUSL)
- **Date Submitted:** 2026/12/04

## Application Preview

![IUW Palindrome Studio GUI](output.png)

## Key Features

- **Custom LIFO Stack (`CharStack`):** Built from scratch using a primitive `char[]` array and top pointer instead of relying on built-in utilities like `StringBuilder.reverse()` or `java.util.Stack`.
- **Input Sanitization & Normalization:** Converts characters to lowercase (`Character.toLowerCase`) and filters only alphanumeric characters (`a–z`, `0–9`), ignoring spaces, punctuation, and case differences.
- **Step-by-Step Swing Animation:** Uses a `javax.swing.Timer` state machine on the Event Dispatch Thread (EDT) to animate `PUSH`, `POP`, and character-by-character comparison stages with selectable speeds (**Slow:** `140ms`, **Normal:** `65ms`, **Fast:** `25ms`).
- **Custom 2D Graphics (`Graphics2D`):**
  - Animated gradient title pill (`Created by Induru Udakara`) in `Ticker`.
  - SEUSL emblem renderer (`SeuslLogo`) with external logo lookup (`seusl_logo.png`, `seusl.png`, `src/seusl_logo.png`) and fallback vector drawing using `Ellipse2D` and `Arc2D`.
  - Real-time stack buffer canvas (`Canvas`) with `TOP`, `OK`, and `ERR` indicators and pulsing highlight effects.
- **Evaluation History & Quick Samples:** Includes one-click sample buttons (`LEVEL`, `racecar`, `ICT`, `INDURU`), progress tracking, match counters, and a color-coded history list (`PALINDROME` in green, `NOT PALINDROME` in red).

## Object-Oriented Programming (OOP) Design

- **Encapsulation:** Internal stack storage (`private final char[] d`) and stack pointer (`private int top`) are encapsulated inside `CharStack` and accessed via `push(char)`, `pop()`, `isEmpty()`, and `snap()`.
- **Immutability:** Uses a Java `record Result(String raw, String cleaned, String reversed, int matched, boolean valid, boolean ok)` to safely pass evaluation results.
- **Inheritance & Polymorphism:** `Ticker`, `SeuslLogo`, and `Canvas` extend `javax.swing.JPanel`, and `PalindromeFrame` extends `javax.swing.JFrame`, overriding `paintComponent(Graphics g)` for custom rendering.
- **Aggregation & UI Helpers:** `PalindromeFrame` assembles sub-panels using `BorderLayout`, `GridBagLayout`, `GridLayout`, and `FlowLayout`, supported by helper methods (`pnl()`, `cap()`, `lbl()`, `pill()`, `fld()`, `btn()`).

## Data Structures & Algorithms (DSA) & Complexity

1. **Stage 1 — Normalization:** Scans input characters, converts to lowercase, and stores alphanumeric characters (`a–z`, `0–9`) into array `b` of length `n`.
2. **Stage 2 — LIFO Push:** Pushes each normalized character from `b` onto `CharStack`.
3. **Stage 3 — Pop & Compare:** Pops characters into `rv` (reversing order due to LIFO) and compares each character against `b[i]` while counting matches.

| Operation / Stage | Time Complexity | Space Complexity | Notes |
| :--- | :--- | :--- | :--- |
| Text Sanitization | $O(N)$ | $O(N)$ | Single pass over input of length $N$; normalized length is $n$ |
| `push` / `pop` / `isEmpty` | $O(1)$ | $O(n)$ | Direct index access; `pop()` throws `IllegalStateException` when empty |
| `snap()` | $O(k)$ | $O(k)$ | Copies active stack elements ($k \le n$) for safe UI rendering |
| Full Palindrome Evaluation | $O(N)$ | $O(n)$ | Sequential normalization, push, pop, and comparison steps |

## Sample Test Results

| Test ID | Raw Input | Normalized | LIFO Reversed | Result |
| :--- | :--- | :--- | :--- | :--- |
| `Test-01` | `LEVEL` | `level` | `level` | `PALINDROME (5/5)` |
| `Test-02` | `racecar` | `racecar` | `racecar` | `PALINDROME (7/7)` |
| `Test-03` | `INDURU` | `induru` | `urudni` | `NOT PALINDROME (0/6)` |
| `Test-04` | `ICT` | `ict` | `tci` | `NOT PALINDROME (1/3)` |

## Tech Stack & Tools

- **Language:** Java (JDK 17+)
- **UI & Graphics:** Java Swing (`javax.swing`), Java 2D (`java.awt`, `java.awt.geom`)
- **IDE:** Apache NetBeans IDE 25

## How to Run

1. Open `CustomStackQueuePalindrome.java` in **Apache NetBeans** (or any Java 17+ IDE / terminal).
2. Compile and run `CustomStackQueuePalindrome`:
   ```bash
   javac CustomStackQueuePalindrome.java
   java CustomStackQueuePalindrome
