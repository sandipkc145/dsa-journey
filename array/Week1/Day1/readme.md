# Week 1: Arrays — Day 1 (December 16, 2026)

**Month 1 · Programming and DSA Foundations**  
**Topic:** Array Fundamentals in Java

---

## 1. What is an Array?
An **array** is a fixed-size container where we can store multiple values of the **same data type** (such as `int`, `float`, or `char`).

* In Java, an array is an **object** that inherits from the `Object` class.
* The actual array values are stored in **heap memory**, while the reference variable is held on the **stack** and points to that stored memory address in the heap.

---

## 2. How to Initialize an Array in Java
Here are the **4 ways** to declare and initialize an array in Java:

```java
// 1. Array literal (declare and initialize in one line)
int[] score = {1, 2, 3, 4};

// 2. Explicit `new` keyword with initial values
int[] score = new int[]{1, 2, 3, 4};

// 3. Declare first, then allocate fixed size (default values are 0 for int)
int[] score;
score = new int[5];

// 4. Reassigning an already-declared array variable with new values
score = new int[]{1, 2, 3, 4};
```

---

## 3. `.length` vs `.length()`

| Feature | Used On | Type | What It Returns |
| :--- | :--- | :--- | :--- |
| `.length` | Arrays (`arr.length`) | Property (`final` field) | Total capacity of the array (`max index + 1`) |
| `.length()` | Strings (`str.length()`) | Method (function) | Number of characters in the `String` |

---

## 4. The `new` Keyword
* The **`new`** keyword dynamically allocates memory for the array object in the **heap** and returns a reference to it.

---

## 5. Indexing, Accessing, and Updating
* **Zero-based indexing:** Indexing in Java arrays always starts from `0`.
* **Length formula:** $\text{length} = \text{max index} + 1$ (valid indices are `0` to `arr.length - 1`).
* **Accessing (reading) an element:**
  ```java
  value = arr[i];
  ```
* **Updating (writing) an element:**
  ```java
  arr[i] = value;
  ```

---

## 6. Day 1 Practice Questions

1. **Create, Read, and Update:**  
   Create an `int` array of length `4` using `new int[4]`, set index `0` to `12` and index `3` to `48`, print its `.length`, and print the value at index `3`.

2. **Print Every Element:**  
   Declare `int[] values = {5, 15, 25, 35, 45};` and print each element along with its index using a loop.

3. **Spot the Mistake:**  
   Given `int[] scores = {70, 80, 90};`, what happens if you access `scores[3]`, and how should you update the last element instead?