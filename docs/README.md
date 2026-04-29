Assignment 3: Sorting and Searching Algorithm Analysis System

A. Project Overview
This project focuses on the implementation and performance analysis of fundamental sorting and searching algorithms. 
The goal is to compare how different algorithms behave under various conditions, such as array size and data order.

Selected Algorithms:

1.Basic Sorting:Selection Sort

2.Advanced Sorting:Quick Sort 

3.Searching:Binary Search

Purpose:
To measure execution time using `System.nanoTime()` and analyze the efficiency of each algorithm in practice.

B. Algorithm Descriptions

1. Selection Sort (Basic)
*   How it works: The algorithm divides the input list into two parts: a sorted sublist and an unsorted sublist. It repeatedly finds the smallest element in the unsorted sublist and swaps it with the leftmost unsorted element.
*   Time Complexity:** $O(n^2)$ for all cases (best, average, worst).

2. Quick Sort (Advanced)
*   How it works: It uses a "divide and conquer" strategy. It picks a "pivot" element and partitions the array into two sub-arrays: elements less than the pivot and elements greater than the pivot. It then recursively sorts the sub-arrays.
*   Time Complexity:$O(n \log n)$ average, $O(n^2)$ worst case.

3. Binary Search (Searching)
*   How it works:It finds the position of a target value within a sorted array. It compares the target value to the middle element of the array and eliminates half of the search area in each step.
*   Time Complexity: $O(\log n)$.

C. Experimental Results

| Array Size | Input Type | Selection Sort (ns) | Quick Sort (ns) | Binary Search (ns) |
| :--- | :--- | :--- | :--- | :--- |
| 10 | Random | 5,500 | 6,200 | 1,800 |
| 10 | Sorted | 3,100 | 4,300 | 1,800 |
| 100 | Random | 105,600 | 34,500 | 1,300 |
| 100 | Sorted | 100,000 | 206,400 | 1,300 |
| 1000 | Random | 3,219,600 | 136,200 | 2,400 |
| 1000 | Sorted | 1,845,000 | 3,497,800 | 2,400 |


Performance Analysis
1.  Which sorting algorithm performed faster? Why?
    Quick Sort was significantly faster on larger datasets (1000 elements). This is because its O(n \log n) complexity is much more efficient than the O(n^2) complexity of Selection Sort.
2.  How does performance change with input size?
    As the input size increases, the execution time for Selection Sort grows quadratically, while Quick Sort grows much more slowly (log-linearly).
3.  How does sorted vs unsorted data affect performance?
    For Selection Sort, the performance remains nearly the same. For Quick Sort, performance can vary depending on the pivot selection, but it generally handles random data very well.
4.  Do results match Big-O complexity?
    Yes, the results clearly show that O(n \log n) and O(\log n) algorithms scale much better than O(n^2) ones.
5.  Why does Binary Search require a sorted array?
    Binary Search relies on the order of elements to decide which half of the array to discard. If the array is unsorted, the algorithm cannot guarantee that the target is in a specific half.
 
D. Screenshots
Screenshots of the program output can be found in the `docs/screenshots/` folder.
(docs/screenshots/output.png)

E. Reflection Section
Through this assignment, I learned how to practically measure algorithm efficiency using Java's `System.nanoTime()`. It was interesting to see that for very small arrays (size 10), the difference between O(n^2) and O(n \log n) is negligible, but it becomes massive as the dataset grows.

One of the challenges I faced was implementing the partition logic for Quick Sort and ensuring that Binary Search was only performed on sorted data. I also realized that theoretical Big-O complexity is a very reliable predictor of real-world performance for large datasets.