# Week 1 – Day 4: Searching and Frequency

**Date:** December 19, 2026  
**Topic:** Searching and Frequency  
**Language:** Java  
**Week:** 1

## 📚 What Does Searching and Frequency Mean?

**Searching:** Searching means finding a particular element inside an array. We check the elements one by one until we find the element we are looking for. This technique is called Linear Search.

**Frequency:** Frequency means how many times a particular element appears in an array.

For example:

```java
int[] arr = {2, 4, 2, 5, 2, 7};
```

The frequency of `2` is `3` because it appears three times in the array.

## 🎯 Learning Objectives

- Understand Linear Search.
- Find the position of an element in an array.
- Count how many times an element occurs.
- Understand and use Boolean variables.
- Practise searching through arrays using loops and conditions.

## 💻 Practice Questions

### Question 1: Search for an Element

**File:** `SearchElement.java`

Given an integer array and a target number, determine whether the target number exists in the array.

For example:

```java
int[] arr = {10, 20, 30, 40, 50};
int target = 30;
```

Expected output:

```text
Element found.
```

If the target does not exist, display:

```text
Element not found.
```

### Question 2: Find the Index of an Element

**File:** `FindIndex.java`

Given an integer array and a target number, find the index at which the target number first appears.

For example:

```java
int[] arr = {12, 25, 36, 48, 59};
int target = 36;
```

Expected output:

```text
Index: 2
```

If the target does not exist, display `-1`.

### Question 3: Count the Frequency of an Element

**File:** `CountOccurrences.java`

Given an integer array and a target number, calculate how many times the target number appears in the array.

For example:

```java
int[] arr = {2, 4, 2, 5, 2, 7};
int target = 2;
```

Expected output:

```text
Element: 2
Frequency: 3
```

### Question 4: Find the First and Last Occurrence

**File:** `FirstAndLastOccurrence.java`

Given an integer array and a target number, find the index of its first occurrence and its last occurrence.

For example:

```java
int[] arr = {5, 2, 8, 2, 9, 2, 4};
int target = 2;
```

Expected output:

```text
First occurrence: 1
Last occurrence: 5
```

If the target does not exist, display an appropriate message.

## 📌 Java Concepts

- Linear Search
- Boolean variables
- Counter variables
- `for` loops
- `if` and `else` conditions
- Array indexing

## ✅ Day 4 Completion Goals

- Understand searching and frequency.
- Complete all four practice questions.
- Test programs with different inputs.
- Organize Java files in the Day 4 folder.
- Create and update this README.
- Push your completed work to GitHub.

**Keep practising and focus on understanding the logic behind every problem.**