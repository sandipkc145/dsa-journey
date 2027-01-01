# Week 3 - Day 2: Binary Search Fundamentals

**Date:** January 1, 2027  
**Author:** Sandip KC  
**Topic:** Java DSA – Searching Algorithms

## Learning Objectives

Today I learned the fundamentals of Binary Search and how it works with sorted arrays.

Topics I studied:

- Understanding Binary Search.
- Why Binary Search requires a sorted array.
- Understanding `start`, `end`, and `mid`.
- Finding the middle index.
- Using `while` loops for Binary Search.
- Comparing the target with `arr[mid]`.
- Updating search boundaries.
- Understanding when to return an index and when to return `-1`.

## What I Learned

Binary Search is an efficient searching algorithm that works on sorted arrays.

Instead of checking every element one by one, I check the middle element and eliminate half of the search space in each iteration.

I learned these important rules:

| Condition | Action |
|---|---|
| `target == arr[mid]` | Return `mid` |
| `target > arr[mid]` | Search right half |
| `target < arr[mid]` | Search left half |
| `start > end` | Return `-1` |

I also learned that:

- `start = 0`
- `end = arr.length - 1`
- `mid = start + (end - start) / 2`
- `while (start <= end)` allows me to check the last remaining element.

## Mistakes I Made

While implementing Binary Search, I made several mistakes. These mistakes helped me understand the algorithm better.

**1. Incorrect middle calculation**

Initially, I used:

`(start - end) / 2`

This was incorrect. I learned that I need to calculate the middle using the starting and ending boundaries.

**2. Comparing the target with the middle index**

I initially compared the target with `mid` instead of `arr[mid]`.

I understood that `mid` represents an index, while `arr[mid]` represents the actual array value.

**3. Updating the boundaries incorrectly**

At first, I tried assigning `mid` directly to the boundaries.

I learned that I must eliminate the middle element after checking it:

- `start = mid + 1`
- `end = mid - 1`

**4. Confusing increment and decrement**

I experimented with `mid++`, `++mid`, and `--mid`.

I learned the difference between pre-increment and post-increment and understood why writing `mid + 1` and `mid - 1` makes my code easier to read.

**5. Reversing the search condition**

I initially used the wrong comparison when deciding which half to search.

I corrected my understanding:

- If the target is greater than the middle value, I move right.
- If the target is smaller than the middle value, I move left.

**6. Understanding the loop condition**

I initially considered using `while (start < end)`.

I learned why `while (start <= end)` is important: even when only one element remains, I still need to check it.

## Practice Problems

1. Implement basic iterative Binary Search.
2. Search for a target that does not exist in the array.
3. Search for the first element.
4. Search for the last element.
5. Test Binary Search with an even-length array.
6. Test Binary Search with an odd-length array.
7. Test Binary Search with a single-element array.

## Progress

Today I implemented Binary Search and corrected my mistakes through practice.

I can now understand how the search boundaries move and why half of the array can be eliminated in each iteration.

I also feel more confident solving this type of problem independently.

**Next Goal:** Continue practicing Binary Search with different test cases and edge cases.

---

**Week 3 | Day 2 Completed**  
*Sandip KC*