# Java DSA Journey – Week 3, Day 2

**Date:** January 1, 2027  
**Topic:** Binary Search Fundamentals  
**Language:** Java  
**Week:** 3 – Searching and Sorting

## Today's Goal

Understand how Binary Search works, why it requires a sorted array, and how to implement iterative Binary Search using Java.

## Topics Covered

- What is Binary Search?
- Difference between Linear Search and Binary Search.
- Why Binary Search requires sorted arrays.
- Understanding search boundaries.
- Understanding `start`, `end`, and `mid`.
- Calculating the middle index.
- Dividing the search space into two halves.
- Understanding how Binary Search eliminates unnecessary comparisons.
- Handling cases where the target element is not found.

## Java Concepts Practised

- `while` loops
- `if`, `else if`, and `else`
- Integer division
- Array indexing
- Updating variables
- Returning values from methods

## Binary Search Logic

1. Initialize the starting and ending indexes.
2. Calculate the middle index.
3. Compare the middle element with the target.
4. If they match, return the middle index.
5. If the target is greater, search the right half.
6. If the target is smaller, search the left half.
7. Continue until the target is found or the search range becomes empty.

## Practice Problems

- Implement iterative Binary Search from scratch.
- Search for an existing element in a sorted array.
- Handle a target that does not exist.
- Search for the first element.
- Search for the last element.
- Test arrays with an even and odd number of elements.

## Algorithm Analysis

| Case | Time Complexity |
|---|---|
| Best Case | O(1) |
| Average Case | O(log n) |
| Worst Case | O(log n) |

**Space Complexity:** O(1) for iterative Binary Search.

## Linear Search vs Binary Search

| Feature | Linear Search | Binary Search |
|---|---|---|
| Array requirement | Unsorted or sorted | Sorted |
| Search method | One by one | Divide and conquer |
| Worst-case time | O(n) | O(log n) |
| Extra space | O(1) | O(1) |

## Key Takeaways

- Understood the importance of sorted arrays in Binary Search.
- Learned how search boundaries work.
- Understood how to calculate the middle index.
- Learned how to eliminate half of the search space.
- Practised using `while` loops for searching.
- Understood why Binary Search is faster for large sorted arrays.

## Progress

- Understand Binary Search logic.
- Implement iterative Binary Search independently.
- Test different target positions.
- Explain the algorithm without looking at notes.
- Understand its time and space complexity.

---

**Next:** Week 3 – Day 3: Binary Search Variations

**Goal:** Explore different applications and variations of Binary Search.