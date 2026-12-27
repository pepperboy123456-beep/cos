# LC 128 - Longest Consecutive Sequence

**Date:** December 21, 2026  
**Status:** Solved with hints  
**Approach:** HashSet  
**Time:** O(n) average  
**Space:** O(n)

## 1. My initial approach

My first instinct was to use a HashMap:

`map[number] = map[number - 1] + 1`

The value would represent the length of the consecutive sequence ending at that number.

I expected O(n) time and O(n) space.

### What I missed

This approach depends on the order in which numbers arrive.

Consider `[6, 7, 5]`:

| Number | Stored length |
|---|---|
| 6 | 1 |
| 7 | 2 |
| 5 | 1 |

My algorithm would return **2**, but the correct answer is **3**.

When 5 arrives, the lengths already stored for 6 and 7 aren't automatically updated.

**Lesson:** An algorithm that relies on previously computed values may fail when the input is unsorted.

## 2. Hint #1 - Store all numbers before processing

I was guided to separate discovering the numbers from counting sequences.

Instead of immediately calculating lengths, insert every number into a `HashSet`.

For `[6, 7, 5]`, the set contains `{5, 6, 7}`.

Now I can check whether any number exists regardless of its original position.

This removes the dependency on input order.

## 3. Hint #2 - Identify sequence beginnings

The key insight I needed was:

**Only start counting if the previous number doesn't exist.**

`!set.contains(number - 1)`

For example:

- 6: 5 exists, so skip.
- 7: 6 exists, so skip.
- 5: 4 doesn't exist, so start counting.

This prevents us from repeatedly traversing the same sequence.

## 4. Hint #3 - What does counting actually mean?

I initially thought we still needed a HashMap to store the sequence length associated with each number.

I needed clarification that **a HashSet alone is sufficient**.

Starting at 5:

- Check whether 6 exists. Yes - length 2.
- Check whether 7 exists. Yes - length 3.
- Check whether 8 exists. No - stop.

The sequence length is 3.

Keep track of the maximum length found across all sequences.

## 5. My follow-up: Would the original approach work on sorted input?

I asked whether my original HashMap algorithm would work if the numbers were sorted.

**Yes**, when numbers are processed in increasing order and duplicates are handled correctly.

However, sorting introduces O(n log n) time.

There's also an advanced O(n) HashMap approach that merges sequence lengths at their boundaries, but the HashSet approach is simpler.

## 6. Feedback on my Java implementation

After receiving the algorithmic hints, I wrote `HashSetApproach_2026.java`.

The core algorithm was correct, but two issues came up during review.

### Issue 1 - Empty array

I initialized `maxCount = 1`.

For an empty array, the answer should be 0.

**Fix:** Initialize `maxCount = 0`.

### Issue 2 - Duplicate numbers

I iterated over the original input array.

For `[1, 1, 1, 2, 3, 4]`, this would process the sequence beginning at 1 three times.

**Fix:** Iterate over the unique elements in the HashSet instead.

Also account for integer overflow when checking `number - 1` or `number + 1`.

## 7. Why the optimized solution is O(n)

- Building the HashSet takes O(n) average time.
- Each distinct number is inspected once in the outer loop.
- The inner loop runs only from the beginning of a sequence.
- Each distinct number belongs to at most one counted sequence.

**Overall: O(n) average time and O(n) space.**

## 8. What I want to remember

1. Be suspicious when my algorithm depends on the order in which elements arrive.
2. Consider storing all elements first so I can reason independently of input order.
3. Look for the *beginning* of a sequence instead of processing every element as a potential starting point.
4. Don't use a HashMap when a HashSet provides all the information needed.
5. Test empty arrays, duplicates, negative numbers, and integer boundaries.

## 9. Next review

**Goal:** Solve LC 128 again, without opening this file or my previous solution.

**Target:** Derive and implement the O(n) HashSet algorithm independently within 20 minutes.

**What to check:** Can I identify the sequence-starting condition without being prompted?

**Current assessment:** Understood the algorithm and implemented it after receiving three conceptual hints. Not yet independently solved.

## 10. Revision #2 - December 24, 2026

**File:** `Solution_2026.java`  
**Attempt:** Second spaced attempt, more than one day after December 21  
**Algorithm recall:** Independent - I explained the HashSet and sequence-start approach before coding.  
**Java implementation:** Written independently, with no hints before submission.  
**Time to solution:** Not recorded.  
**Help after submission:** Code review and an explanation of the required corrections.  
**Assessment:** Main algorithm recalled independently; full edge-case and complexity correctness needed corrections. Not yet independently mastered end-to-end.

### What I got right without hints

- Build a `HashSet` of the input numbers.
- Only count a sequence when the previous value is absent.
- Extend forward and track the longest count.
- Handle `null` and empty arrays; return the right result on the main example.
- Explain the intended average O(n) algorithm and O(n) space.

### Mistake I repeated: iterating over `nums`

I used `for (int i = 0; i < nums.length; i++)` to find sequence starts, even though the set contained unique values. This is the **same duplicate-work mistake from December 21**. The answer can still be correct, but an input with many copies of the same sequence start can trigger repeated scans and O(n^2) work.

**Fix:** Iterate `for (int num : set)` so each distinct start is considered only once. This is essential to the average O(n) argument, not just a style change.

### Edge case I needed explained: integer overflow

Java `int` wraps at its boundaries: `Integer.MIN_VALUE - 1` becomes `Integer.MAX_VALUE`, and `Integer.MAX_VALUE + 1` becomes `Integer.MIN_VALUE`. Those extremes are **not** consecutive numbers.

**Fix:** Treat `Integer.MIN_VALUE` as a valid start without subtracting one; while extending the sequence, stop before incrementing `Integer.MAX_VALUE`.

### Minimal edits applied to my submitted implementation

1. Replace the second `for (... nums ...)` with `for (int num : set)`.
2. Start condition: `num == Integer.MIN_VALUE || !set.contains(num - 1)`.
3. Start `next = num`; loop while `next != Integer.MAX_VALUE && set.contains(next + 1)`, then increment `next` and `length`.

Everything else in `Solution_2026.java` was kept as written. The original attempt remains recoverable from Git history.

**Cases to test:** duplicates `[1, 1, 1, 2, 3, 4]` -> 4; empty `[]` -> 0; extremes `[Integer.MIN_VALUE, Integer.MAX_VALUE]` -> 1; top boundary `[Integer.MAX_VALUE-1, Integer.MAX_VALUE]` -> 2.

## 11. Next review - Revision #3

**Earliest:** At least one full day after the December 24 attempt.  
**Goal:** Implement the entire O(n) solution independently, including duplicates and integer boundaries, without reopening this file.  
**Track:** Start/end time, any hints requested, and whether the final implementation needed corrections.


## 12. Revision #3 - December 27, 2026: independent recall and integer-boundary lesson

**Java class submitted in chat:** `Solution_Practice_2026` (same `rev1` package). GitHub commit for this class has not been verified.  
**Initial algorithm recall:** Independent, without a preceding hint in this revision. Built a `HashSet`, identified potential sequence starts, and counted forward.  
**Duration:** Not recorded.  
**Outcome at this point:** The core algorithm was recalled independently, but duplicate-performance and integer-overflow fixes were suggested during review. The last submitted Java still used the unsafe upper-bound expression; a fully corrected final version has not yet been submitted or verified. **Not yet demonstrated end-to-end independently mastered.**

### Actual revision #3 corrections and guidance

1. **Repeated work with duplicates.** The first draft iterated the original `nums` array to find sequence starts, potentially recounting the same sequence for duplicate starts. The reviewer suggested iterating `for (int num : seen)` instead; I made that change.
2. **The smallest integer as a sequence start.** My interim condition was `num != Integer.MIN_VALUE && !seen.contains(num - 1)`, which excluded the smallest integer entirely. After review I changed it to `num == Integer.MIN_VALUE || !seen.contains(num - 1)`.
3. **The largest integer during counting.** My latest submitted loop still checked `num != Integer.MAX_VALUE && seen.contains(num + count)`. The reviewer pointed out that `num + count` can overflow even when `num` itself is not `MAX_VALUE`. The corrected expression was supplied, not independently discovered:

```java
if ((long) num + count <= Integer.MAX_VALUE && seen.contains(num + count)) {
    count++;
} else {
    break;
}
```

The cast happens **before addition**. Once the left condition fails, Java's short-circuit `&&` avoids evaluating the unsafe `int` addition in the set lookup.

### My own understanding after the walkthrough

I explicitly observed: **`Integer.MIN_VALUE` is already the minimum possible Java `int`, so there is no valid `int` predecessor to look for.** This explains why it must qualify as a sequence start. Numerically, `Integer.MIN_VALUE - 1` wraps around to `Integer.MAX_VALUE`; that is Java overflow, not a true consecutive predecessor.

I also correctly reasoned that **removing `13` from a test containing `12` and `14` does not change the answer of 3**, because the separate sequence at the top of the `int` range still has length 3. This was my own follow-up conclusion after the example, not a hint supplied to me.

### Counterexample illustrating both bounds and a missing middle number

```java
int[] nums = {
    Integer.MAX_VALUE - 2, Integer.MIN_VALUE + 1,
    12, Integer.MAX_VALUE, Integer.MIN_VALUE,
    14, Integer.MAX_VALUE - 1
};
```

```text
Legitimate sequence A: MAX-2 -> MAX-1 -> MAX      length 3
Legitimate sequence B: MIN -> MIN+1               length 2
12 and 14 are not consecutive without 13.        length 1 each
Correct longest sequence:                        3

Unsafe int arithmetic falsely joins:
MAX-2 -> MAX-1 -> MAX -> MIN -> MIN+1             length 5 (wrong)
```

At `num = MAX-2`, with `count = 3`, `(long) num + count` is `2147483648`, greater than `Integer.MAX_VALUE`. A pure `int` addition instead wraps to `Integer.MIN_VALUE`, which appears in the set and wrongly extends the sequence.

**Next check:** Confirm the overflow-safe fix in the actual Java submission and record elapsed time if known. Since guidance was required, a future spaced attempt at least 24 hours later is needed to establish fully independent mastery of boundaries and complexity. Don't infer independent mastery from a corrected implementation.

## 13. Revision #3 final corrected Java submission - December 27, 2026

After discussing why `(long) num + count <= Integer.MAX_VALUE` is needed, I submitted the corrected `Solution_Practice_2026` code. One intermediate submission accidentally used `>` instead of `<=` and failed ordinary consecutive sequences; that reversed operator was identified during review and I corrected it in the last submission.

The final submitted inner condition was:

```java
if ((long) num + count <= Integer.MAX_VALUE && seen.contains(num + count)) {
    count++;
} else {
    break;
}
```

The surrounding code iterates distinct values with `for (int num : seen)`, recognizes `Integer.MIN_VALUE` as a start with `num == Integer.MIN_VALUE || !seen.contains(num - 1)`, and handles null/empty input.

**Verification:** The assistant compiled a copy of the submitted Java method with OpenJDK 21 and ran 10 explicit test arrays plus null and 10,000 randomized arrays against an independent sorted-set reference implementation; all passed. The user's GitHub Java file was **not** changed or verified as pushed. The example `{6, 100, 4, 200, 1, 3, 2, 5, 7}` returns 7.

**Complexity:** O(n) expected time and O(n) auxiliary space, because the distinct starts each scan a disjoint sequence.

**Assessment:** Revision #3 completed with independent algorithm recall and independently written initial implementation, then guided correction of duplicate-performance and integer-boundary issues. Correct final Java submitted, but not an end-to-end unaided solution. **Elapsed time still not recorded.** Schedule another independent attempt **no earlier than 24 hours after December 27, 2026**; focus on duplicate-work prevention and safe arithmetic without prompts.
