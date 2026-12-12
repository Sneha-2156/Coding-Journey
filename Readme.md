# 🚀 Coding Journey

A day-by-day log of my **Java + DSA practice**, built one problem at a time. Each file is a single, focused problem with the logic explained in comments, and the time/space complexity of every solution is listed in the tables below.

> Goal: become job-ready and interview-confident in full-stack Java by building a strong DSA foundation.

**Progress so far:** 14 days · 90 problems · 94 solution files (brute force → optimized)

---

## 📂 Structure

```
Coding-Journey/
├── day01/   # Basics: math, arrays, strings, searching               (p1 – p20)
├── day02/   # Hashing, two pointers, sorting, recursion              (p21 – p29)
├── day03/   # Recursion vs iteration, binary search, math tricks     (p30 – p35)
├── day04/   # Arrays: greedy, Kadane, prefix/suffix, intervals       (p36 – p40)
├── day05/   # Two pointers & strings: rain water, anagram, prefix    (p41 – p45)
├── day06/   # Arrays: rotation, matrix, Dutch flag, majority         (p46 – p50)
├── day07/   # Permutations, 3Sum, prefix sum + hashing               (p51 – p55)
├── day08/   # Linked list basics, string reversal, XOR               (p56 – p60)
├── day09/   # Prefix sum, 2D arrays, XOR, binary search on partition (p61 – p65)
├── day10/   # Linked lists: merge, cycle, remove nth; climbing stairs (p66 – p70)
├── day11/   # PriorityQueue, tree preorder, first star patterns      (p71 – p75)
├── day12/   # Pattern printing: triangles & number patterns          (p76 – p80)
├── day13/   # Pattern printing: Floyd's, 0–1 and pyramid patterns    (p81 – p85)
└── day14/   # Pattern printing: butterfly, diamond, Pascal's triangle (p86 – p90)
```

Each file is named `p<number>.java`. When a problem has more than one approach, the better one gets a letter suffix:

- Day 2: `p26` → `p26b` (second, better approach)
- Day 3: each approach has its own file number (`p30`, `p31`, …)
- Day 4: `p36` → `p36a`, `p37` → `p37a` (brute force first, optimized `a` version next)
- Days 5–14: one file per problem. A problem I come back to gets a new number and is marked as a revisit (for example `p64` revisits `p60`, and `p69` revisits `p56`)

---

## 📅 Progress

### Day 1 — Fundamentals

| File | Problem | Time | Space |
|------|---------|------|-------|
| p1 | Check even or odd | O(1) | O(1) |
| p2 | Positive, negative or zero | O(1) | O(1) |
| p3 | Largest of two numbers | O(1) | O(1) |
| p4 | Sum of first n natural numbers | O(n) | O(1) |
| p5 | Factorial of a number | O(n) | O(1) |
| p6 | Reverse a number | O(d) | O(1) |
| p7 | Count digits | O(d) | O(1) |
| p8 | Check prime number | O(√n) | O(1) |
| p9 | First n Fibonacci numbers | O(n) | O(1) |
| p10 | Largest element in an array | O(n) | O(1) |
| p11 | Palindrome number | O(n) | O(1) |
| p12 | GCD (Euclidean algorithm) | O(log min(a,b)) | O(1) |
| p13 | Smallest element in an array | O(n) | O(1) |
| p14 | Sum of array elements | O(n) | O(1) |
| p15 | Second-largest distinct element | O(n) | O(1) |
| p16 | Reverse an array (two pointers) | O(n) | O(1) |
| p17 | Linear search | O(n) | O(1) |
| p18 | Reverse a string | O(n) | O(n) |
| p19 | Palindrome string (two pointers) | O(n) | O(1) |
| p20 | Binary search | O(log n) | O(1) |

### Day 2 — Hashing, Sorting & Recursion

| File | Problem | LC | Approach | Time | Space |
|------|---------|----|----------|------|-------|
| p21 | Frequency of each element | – | HashMap | O(n) | O(n) |
| p22 | Find duplicate elements | – | HashSet | O(n) | O(n) |
| p23 | Move all zeros to the end | 283 | Index pointer | O(n) | O(1) |
| p24 | Remove duplicates from sorted array | 26 | Two pointers | O(n) | O(1) |
| p25 | Find the missing number | 268 | Sum formula n(n+1)/2 | O(n) | O(1) |
| p26 | Two Sum | 1 | Brute force | O(n²) | O(1) |
| p26b | Two Sum | 1 | HashMap (optimized) | O(n) | O(n) |
| p27 | Bubble sort | – | Nested loops | O(n²) | O(1) |
| p27b | Bubble sort | – | With early-exit `swapped` flag | O(n²) / best O(n) | O(1) |
| p28 | Selection sort | – | Min-index swap | O(n²) | O(1) |
| p29 | Factorial | – | Recursion | O(n) | O(n) |

### Day 3 — Recursion, Binary Search & Math Tricks

| File | Problem | LC | Approach | Time | Space |
|------|---------|----|----------|------|-------|
| p30 | Fibonacci number | 509 | Recursion (brute force) | O(2ⁿ) | O(n) |
| p31 | Fibonacci number | 509 | Iteration (two variables) | O(n) | O(1) |
| p32 | First & last position of element | 34 | Binary search (keep going left/right) | O(log n) | O(1) |
| p33 | Repeat & missing number | 645 | Brute force counting | O(n²) | O(1) |
| p34 | Repeat & missing number | 645 | Frequency array | O(n) | O(n) |
| p35 | Repeat & missing number | 645 | Sum + sum of squares (optimal) | O(n) | O(1) |

### Day 4 — Arrays: Greedy, Kadane, Prefix/Suffix & Intervals

| File | Problem | LC | Approach | Time | Space |
|------|---------|----|----------|------|-------|
| p36 | Best time to buy & sell stock | 121 | Brute force (every buy/sell pair) | O(n²) | O(1) |
| p36a | Best time to buy & sell stock | 121 | Track the minimum price so far (optimal) | O(n) | O(1) |
| p37 | Maximum subarray | 53 | Brute force (every start/end, running sum) | O(n²) | O(1) |
| p37a | Maximum subarray | 53 | Kadane's algorithm (optimal) | O(n) | O(1) |
| p38 | Contains duplicate | 217 | HashSet | O(n) | O(n) |
| p39 | Product of array except self | 238 | Left pass × right pass (no division) | O(n) | O(1)* |
| p40 | Merge intervals | 56 | Sort by start, then one pass | O(n log n) | O(n) |

*\*O(1) extra space, not counting the output array.*

### Day 5 — Two Pointers & Strings

| File | Problem | LC | Approach | Time | Space |
|------|---------|----|----------|------|-------|
| p41 | Trapping rain water | 42 | Two pointers, track left/right max (optimal) | O(n) | O(1) |
| p42 | Valid palindrome | 125 | Two pointers, skip non-alphanumeric | O(n) | O(1) |
| p43 | Valid anagram | 242 | Count array `int[26]` | O(n) | O(1) |
| p44 | Longest common prefix | 14 | Horizontal scan (shrink the prefix) | O(S)† | O(1) |
| p45 | First unique character in a string | 387 | Count array, two passes | O(n) | O(1) |

*†S = total number of characters across all strings.*

### Day 6 — Arrays: Rotation, Matrix & Voting

| File | Problem | LC | Approach | Time | Space |
|------|---------|----|----------|------|-------|
| p46 | Merge intervals (revisit of p40) | 56 | Sort by start, then one pass | O(n log n) | O(n) |
| p47 | Rotate array | 189 | Three reversals | O(n) | O(1) |
| p48 | Rotate image | 48 | Transpose, then reverse each row | O(n²) | O(1) |
| p49 | Sort colors | 75 | Dutch national flag (low / mid / high) | O(n) | O(1) |
| p50 | Majority element | 169 | Boyer–Moore voting | O(n) | O(1) |

### Day 7 — Permutations, 3Sum & Prefix Sums

| File | Problem | LC | Approach | Time | Space |
|------|---------|----|----------|------|-------|
| p51 | Next permutation | 31 | Find pivot, swap, reverse the suffix | O(n) | O(1) |
| p52 | 3Sum | 15 | Sort + two pointers, skip duplicates | O(n²) | O(log n) |
| p53 | Container with most water | 11 | Two pointers, move the shorter line | O(n) | O(1) |
| p54 | Subarray sum equals K | 560 | Prefix sum + HashMap | O(n) | O(n) |
| p55 | Longest consecutive sequence | 128 | HashSet, start only at sequence beginnings | O(n) | O(n) |

### Day 8 — Linked Lists, Strings & XOR

| File | Problem | LC | Approach | Time | Space |
|------|---------|----|----------|------|-------|
| p56 | Middle of the linked list | 876 | Slow & fast pointers | O(n) | O(1) |
| p57 | Reverse linked list | 206 | Iterative: flip each link with `prev` / `curr` / `next` | O(n) | O(1) |
| p58 | Reverse string | 344 | Two pointers, swap from both ends | O(n) | O(1) |
| p59 | Reverse words in a string III | 557 | Split into words, reverse each with `StringBuilder` | O(n) | O(n) |
| p60 | Single number | 136 | XOR of all elements (pairs cancel out) | O(n) | O(1) |

### Day 9 — Prefix Sums, 2D Arrays & Binary Search

| File | Problem | LC | Approach | Time | Space |
|------|---------|----|----------|------|-------|
| p61 | Running sum of 1D array | 1480 | Prefix sum, updated in place | O(n) | O(1) |
| p62 | Richest customer wealth | 1672 | Sum each customer's row, track the max | O(m·n) | O(1) |
| p63 | Contains duplicate (revisit of p38) | 217 | Brute force, nested loops | O(n²) | O(1) |
| p64 | Single number (revisit of p60) | 136 | XOR of all elements | O(n) | O(1) |
| p65 | Median of two sorted arrays | 4 | Binary search on the partition of the smaller array | O(log(min(m, n))) | O(1) |

### Day 10 — Linked Lists & Climbing Stairs

| File | Problem | LC | Approach | Time | Space |
|------|---------|----|----------|------|-------|
| p66 | Merge two sorted lists | 21 | Dummy node + tail pointer | O(m + n) | O(1) |
| p67 | Linked list cycle | 141 | Floyd's slow & fast pointers | O(n) | O(1) |
| p68 | Remove Nth node from end | 19 | Dummy node + two pointers kept n apart | O(n) | O(1) |
| p69 | Middle of the linked list (revisit of p56) | 876 | Slow & fast pointers | O(n) | O(1) |
| p70 | Climbing stairs | 70 | Iteration with two variables (Fibonacci pattern) | O(n) | O(1) |

### Day 11 — PriorityQueue, Trees & First Patterns

| File | Problem | LC | Approach | Time | Space |
|------|---------|----|----------|------|-------|
| p71 | PriorityQueue basics | – | `offer` / `peek` / `poll` / `size`, custom `Comparator` for a max-heap | offer & poll O(log n), peek O(1) | O(n) |
| p72 | Binary tree preorder traversal | 144 | Recursion: root → left → right | O(n) | O(h)‡ |
| p73 | Rectangle pattern | – | Nested loops | O(n·m) | O(1) |
| p74 | Hollow rectangle pattern | – | Nested loops, `*` only on the border | O(n·m) | O(1) |
| p75 | Half pyramid | – | Inner loop runs up to the row number | O(n²) | O(1) |

*‡h = height of the tree (recursion stack).*

### Day 12 — Pattern Printing: Triangles & Number Patterns

| File | Pattern | Key idea |
|------|---------|----------|
| p76 | Reverse half pyramid | Outer loop counts down from n, inner loop runs up to `i` |
| p77 | Number triangle (`1`, `12`, `123` …) | Print `j` while the inner loop runs up to `i` |
| p78 | Inverted number triangle (`12345` … `1`) | Same as p77, with the outer loop counting down |
| p79 | Inverted triangle of 1s | Print a fixed value, rows shrink from n to 1 |
| p80 | Triangle of 1s | Print a fixed value, rows grow from 1 to n |

### Day 13 — Pattern Printing: Floyd's, 0–1 & Pyramids

| File | Pattern | Key idea |
|------|---------|----------|
| p81 | Floyd's triangle | One counter that keeps increasing across rows |
| p82 | 0–1 triangle | Print `1` if `i + j` is even, otherwise `0` |
| p83 | Parallelogram of stars | `n - i` spaces, then `n` stars |
| p84 | Number pyramid (`1`, `2 2`, `3 3 3` …) | `n - i` spaces, then the row number `i` printed `i` times |
| p85 | Palindromic number pyramid | Spaces, then count down `i → 1`, then count up `2 → i` |

### Day 14 — Pattern Printing: Butterfly, Diamond & Pascal

| File | Pattern | Key idea |
|------|---------|----------|
| p86 | Butterfly | Stars, a gap of `2(n - i)` spaces, mirrored stars; then the same in reverse |
| p87 | Diamond | Top half: `n - i` spaces + `2i - 1` stars; bottom half mirrors it |
| p88 | Hollow butterfly | Butterfly, but only the first and last column of each wing is a `*` |
| p89 | Hollow rhombus | Leading spaces + a hollow rectangle (stars on the border only) |
| p90 | Pascal's triangle | Each value comes from the previous one: `num = num × (i - j) / (j + 1)` |

*All pattern programs on Days 11–14 take O(n²) time and O(1) extra space, where n is the number of rows.*

---

## 🧠 Concepts Covered

- **Basics:** conditionals, loops, `Scanner` input
- **Number logic:** digit extraction, reverse, palindrome, GCD, primes, Fibonacci
- **Arrays:** min/max, sum, reverse, second largest
- **Strings:** reverse, palindrome check
- **Searching:** linear search, binary search
- **Hashing:** `HashMap`, `HashSet`, `getOrDefault`
- **Techniques:** two pointers, brute force → optimized approach
- **Sorting:** bubble sort, selection sort
- **Recursion:** base case + recursive case
- **Recursion vs iteration:** why plain recursive Fibonacci blows up
- **Binary search variants:** first and last occurrence
- **Frequency array:** counting without a HashMap
- **Math tricks:** sum and sum of squares to find two unknowns
- **Greedy / one pass:** track the minimum so far to get the best profit
- **Kadane's algorithm:** extend the running subarray or start fresh
- **Prefix & suffix products:** answer for each index from its left and right, without division
- **Sorting + merging:** sort by start, then stretch the current interval's end
- **Custom comparators:** `Arrays.sort` with a lambda on `int[][]`
- **Two pointers from both ends:** trapping rain water, valid palindrome, container with most water
- **Counting with `int[26]`:** anagram check, first unique character
- **Prefix scan:** shrink a prefix word by word (longest common prefix)
- **Reversal tricks:** rotate an array with three reversals, rotate a matrix with transpose + reverse
- **Dutch national flag:** sort 0s, 1s and 2s in one pass with three pointers
- **Boyer–Moore voting:** find the majority element in O(1) space
- **Next permutation:** pivot, swap with the next larger value, reverse the tail
- **3Sum:** sort, fix one number, two pointers for the rest, skip duplicates
- **Prefix sum + HashMap:** count subarrays with sum K in one pass
- **HashSet sequence starts:** only count from a number whose predecessor is missing
- **Linked lists:** `ListNode` class, reverse by flipping links, `prev` / `curr` / `next` pointers
- **Slow & fast pointers:** find the middle of a list, detect a cycle (Floyd's algorithm)
- **Dummy node:** merge two sorted lists and remove the Nth node without special-casing the head
- **XOR trick:** equal numbers cancel out, leaving the single number
- **In-place prefix sum:** running sum without extra space
- **Binary search on a partition:** median of two sorted arrays in O(log(min(m, n)))
- **Dynamic programming (intro):** climbing stairs with two rolling variables
- **PriorityQueue:** `offer`, `peek`, `poll`, and a custom `Comparator` for a max-heap
- **Binary trees:** `Node` class and recursive preorder traversal
- **Pattern printing:** nested loops for rows, columns and spaces; hollow shapes with border checks
- **Pascal's triangle:** build each value from the previous one

---

## ▶️ How to Run

**Requirements:** JDK 25 or later (most files use the simplified instance `void main()` entry point). The few files that use the classic `public static void main(String[] args)` (`p65`, `p66`–`p70`, `p72`) also run on older JDKs.

```bash
# Clone the repository
git clone https://github.com/Sneha-2156/Coding-Journey.git
cd Coding-Journey

# Compile a file
javac day01/p1.java

# Run it (use the package name)
java day01.p1
```

Folder names are zero-padded (`day01` … `day14`) and match each file's `package` line, so use the same name when you run a class, for example `java day14.p90`.

Or just open the folder in IntelliJ IDEA / VS Code and run any file directly.

---

## 🗺️ Roadmap

- [x] Day 1 — Basics, arrays, strings, searching
- [x] Day 2 — Hashing, sorting, recursion
- [x] Day 3 — Recursion, binary search variants, math tricks
- [x] Day 4 — Stock profit, Kadane, duplicates, product except self, merge intervals
- [x] Day 5 — Rain water, palindrome, anagram, common prefix, first unique character
- [x] Day 6 — Merge intervals (revisit), rotate array & image, sort colors, majority element
- [x] Day 7 — Next permutation, 3Sum, container with most water, subarray sum K, longest consecutive
- [x] Day 8 — Middle of list, reverse list, reverse string, reverse words, single number
- [x] Day 9 — Running sum, richest customer, contains duplicate, single number (revisit), median of two sorted arrays
- [x] Day 10 — Merge sorted lists, list cycle, remove Nth from end, middle of list (revisit), climbing stairs
- [x] Day 11 — PriorityQueue basics, preorder traversal, rectangle / hollow rectangle / half pyramid
- [x] Day 12 — Reverse pyramid and number triangle patterns
- [x] Day 13 — Floyd's triangle, 0–1 triangle, parallelogram, number pyramids
- [x] Day 14 — Butterfly, diamond, hollow butterfly, hollow rhombus, Pascal's triangle
- [ ] Day 15 — Coming soon
- [ ] Later — Stacks & queues, binary search trees, heaps, graphs, more dynamic programming

---

## 👩‍💻 Author

**Sneha**

B.E. Computer Science & Engineering, Sir M. Visvesvaraya Institute of Technology, Bengaluru

[GitHub](https://github.com/Sneha-2156) · [LinkedIn](https://www.linkedin.com/in/sneha-m-b-09a70038a)

---

⭐ If this helps your own practice, feel free to star the repo!
