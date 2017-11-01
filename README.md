# Two pointers in Java

November 1, 2017

- **Valid Palindrome** starts at opposite ends of an ASCII string, skips non-alphanumeric characters, and compares each pair ignoring case.
- **Move Zeroes** scans an integer array with a read pointer. A write pointer tracks where the next nonzero belongs. Filling the remaining slots with zeroes preserves the original order of the nonzero values.

Both take O(n) time and O(1) extra space.

```sh
javac TwoPointers.java
java TwoPointers
```

Expected output

```text
true
false
[1, 3, 12, 0, 0]
```
