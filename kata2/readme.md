# Palindrome Checker

Write a Java program that determines whether a word or phrase is a palindrome.

A palindrome reads the same from left to right and from right to left.

The program must:

* Ignore uppercase and lowercase differences.
* Ignore spaces.
* Return `true` if the text is a palindrome.
* Return `false` if it is not.

## Examples

```text
Input: "radar"
Output: true
```

```text
Input: "Java"
Output: false
```

```text
Input: "Anita lava la tina"
Output: true
```

## Method Signature

```java
public static boolean isPalindrome(String text)
```

## Constraints

* Do not use `StringBuilder.reverse()`.
* Compare the characters by traversing the text.
* Handle `null` and empty strings.
* Use English names for classes, methods, variables, and comments.
