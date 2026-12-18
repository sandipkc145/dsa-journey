# Day 3 — December 18, 2026: Finding Elements in Java Arrays

Building on **Day 1 (Array fundamentals & indexing)** and **Day 2 (Scanner input, standard & enhanced `for` loops, reverse traversal, sum & average)**, Day 3 focuses on **state tracking, conditions, and edge cases** when scanning arrays.

---

## Core Concepts to Master

### 1. Variable Initialization
* **Anchor to `arr[0]`:** When finding minimum or maximum values, start with `arr[0]` instead of `0`. Initializing to `0` breaks when all elements in the array are negative.
* **Sentinel values:** If using `Integer.MIN_VALUE` or `Integer.MAX_VALUE` (for example, while tracking the second-largest value), always guard against edge cases where the array holds those extreme values or has fewer than 2 distinct elements.

### 2. Conditions & Comparisons
* **Min / Max updates:** Compare each element against your current tracker using strict `<` or `>`.
* **Second-largest trap (duplicates):** Decide how duplicates should be handled. In `{10, 10, 5}`, the second-largest *distinct* value is `5`, not `10`.
* **Even vs. Odd checks:** Use the modulo operator `%`.
  * Even: `num % 2 == 0`
  * Odd: `num % 2 != 0` *(prefer `!= 0` over `== 1` so negative odd numbers like `-3` are counted correctly).*

### 3. Loop Choice
* **Standard `for` loop:** Use when you need the **index** of the min/max element or want to start at index `1`.
* **Enhanced `for-each` loop:** Clean and concise when you only need element **values** (such as counting even and odd elements).

### 4. One-Pass Thinking ($O(n)$ time, $O(1)$ space)
Aim to solve tasks without sorting the array or scanning it unnecessarily multiple times. When tracking both `max` and `secondMax` in one pass, think carefully about the two update cases:
1. You find a brand-new largest value (shift the old `max` down to `secondMax`, then update `max`).
2. You find a value that isn't the largest, but is strictly smaller than `max` and larger than `secondMax`.

---

## Edge Cases Checklist
Test your solutions against all of these before calling them done:
- [ ] Empty array (`length == 0`) or invalid `Scanner` size (`n <= 0`)
- [ ] Single-element array (`length == 1`)
- [ ] All negative numbers (e.g., `{-10, -5, -2}`)
- [ ] All identical numbers (e.g., `{7, 7, 7}`)
- [ ] Duplicate maximums (e.g., `{10, 10, 5}`)
- [ ] Negative odd and zero values (e.g., `{-3, 0, 2, -1}`)

---

## Day 3 Practice Problems (No Answers — Solve These Yourself)

1. **Largest & Smallest Element**
   * Given a non-empty `int[]` array, find and print both the maximum and minimum values (and optionally their indices).
2. **Second-Largest Element**
   * Find the second-largest *distinct* element in an `int[]` array. Clearly handle cases where no second-largest value exists (e.g., fewer than 2 elements or all values equal).
3. **Count Even and Odd Elements**
   * Count how many elements in the array are even and how many are odd, making sure negative numbers and `0` are handled accurately.
4. **Scanner Integration Drill**
   * Read the array size `n` and elements from the user using `Scanner`, guard against invalid sizes (`n <= 0`), and print the results for Problems 1–3.

---

## Quick Complexity Target
* **Time Complexity:** $O(n)$
* **Space Complexity:** $O(1)$ extra space (excluding the input array itself)