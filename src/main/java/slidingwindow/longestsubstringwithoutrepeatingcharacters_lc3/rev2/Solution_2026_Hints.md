# LC 3 - Longest Substring Without Repeating Characters

**Date:** December 24, 2026  
**Status:** First 2026 attempt - completed with some guidance  
**New implementation:** `Solution_2026.java`  
**Approach:** Sliding window with `Hashtable<Character, Integer>` (last-seen index)  
**Time:** O(n) average  
**Space:** O(min(n, character-set size))  
**Time to solution:** Not recorded  
**Next revision:** At least one full day after this attempt, without looking at this file or the old solutions.

## 1. My initial reasoning - independently derived

I proposed maintaining a table of **character -> last index where it appeared**.

For `"abcabcbb"`, I reasoned:

- After reading `"abc"`, the table contains `a=0, b=1, c=2`. The longest substring so far has length 3.
- The next `a` repeats a character, so I should no longer consider the earlier `a` part of the current substring.
- I introduced `start` to indicate the beginning of the current valid *substring* and proposed moving it to `last occurrence of repeating character + 1`.
- I recognized that a character's existence in the table alone might not imply a repetition in the **current** substring.

I independently identified the main data structure and the moving-start idea before seeing the 2017 implementations.

## 2. Where I needed a prompt - the `"abba"` case

I wondered whether the last-seen index should be checked against `start`. I was asked to reason through `"abba"`.

At index 2 (the second `b`), the previous `b` is at index 1, so `start` becomes 2.

At index 3, `a` was last seen at index 0. That `a` is **outside** the current window beginning at index 2, so it must not move `start` backward.

I reasoned this through correctly after being given the test case.

**Rule:** Only move `start` when the previous occurrence is **at or after** `start`.

```java
if (chLoc >= start) {
    start = chLoc + 1;
}
```

## 3. Clarification I asked for - always update the last-seen index

I asked why `table.put(ch, i)` must run even when an earlier occurrence is outside the current window.

Consider `"abbaca"`:

- When the `a` at index 3 is encountered, its older occurrence at index 0 does not affect the current window.
- But the table must still change from `a=0` to `a=3`.
- Otherwise, when `a` appears again at index 5, we'd mistakenly use the stale index 0.

**Lesson:** Updating the table is unconditional; moving `start` is conditional.

## 4. Java error in my first implementation

I originally wrote:

```java
int chLoc = table.get(ch);
```

This threw a `NullPointerException` on the first unseen character. `Hashtable.get` returns `null` for an absent key; assigning that to an `int` attempts to unbox `null`.

I requested help with **only the exception**, not the algorithm.

The one-line fix provided was:

```java
int chLoc = table.getOrDefault(ch, -1);
```

Since `start` is initially 0, a value of -1 cannot incorrectly count as a repeat within the window.

## 5. Correction I made myself before the final review

In my first implementation, I updated the length and maximum only within the repetition branch. That missed windows that grow without encountering a repeat.

In the revised code, I placed these lines **after** the conditional:

```java
length = i - start + 1;
longest = Math.max(longest, length);
```

The final implementation passed code review without further algorithm changes.

## 6. Complexity and implementation notes

- Each character is processed once by the outer loop, with expected O(1) table access: **O(n) time**.
- The table stores at most one last-seen index per distinct character: **O(min(n, alphabet size)) space**.
- `Hashtable` works. `HashMap` is more conventional in single-threaded interview code because synchronization is unnecessary.
- I guarded `null` and empty input by returning 0. The code initializes `longest = 1`, which is safe after that guard for nonempty input.
- This Java implementation uses `char` (UTF-16 code units), matching typical LC 3 interview constraints; full Unicode code-point handling would be a separate requirement.

## 7. Compared with my 2017 archive - after the attempt

The repository already contains `Solution.java`, `Practice.java`, and `Practice2.java`.

- My 2017 `Solution.java` also tracked last occurrences and protected the start index from moving backward using `Math.max`. It tracked an actual longest substring using `s.substring(...)` and returned its length.
- `Practice.java` and `Practice2.java` used the compact form `low = Math.max(low, table.getOrDefault(c, -1) + 1)`.
- My new `Solution_2026.java` expresses the same boundary check explicitly and tracks only the **length**, avoiding construction of substring objects.

## 8. Tests worth revisiting

| Input | Expected length | Why it matters |
| --- | ---: | --- |
| `"abcabcbb"` | 3 | Basic repeating characters |
| `"bbbbb"` | 1 | All duplicates |
| `"pwwkew"` | 3 | Repetition mid-window |
| `"abba"` | 2 | Do not move `start` backward |
| `"dvdf"` | 3 | Recover after an early repeat |
| `"abcdabcde"` | 5 | Window grows beyond an earlier maximum |
| `""` | 0 | Empty input |

These are expected results and proposed regression cases, not a claim that each was executed during the session.

## 9. Next spaced revision

**Revision #2:** December 25, 2026 or later, at least 24 hours after the December 24 attempt.

Without opening this file or the old Java implementations:

1. State the approach from memory and write the method in Java.
2. Test `"abba"` and a case with more than one repeat.
3. Record time to completion, whether any hints were requested, and whether corrections were needed.
4. Count this as independent mastery only after a correct implementation without guidance.

**Current assessment:** I independently derived the central algorithm and produced the final code, but needed a targeted counterexample and Java API clarification during the first attempt. Not yet independently mastered on spaced recall.
