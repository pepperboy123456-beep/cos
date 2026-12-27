# LC 128 - Longest Consecutive Sequence

**First attempt:** December 21, 2026  
**Latest coding revision:** #3, December 27, 2026 - final corrected implementation now pushed as [`Solution_2026.java`](Solution_2026.java).  
**Current assessment:** Independent core algorithm recall; full implementation correctness achieved after guided performance and integer-boundary fixes. Not yet independently mastered end to end.  
**Approach:** HashSet  
**Time:** O(n) expected  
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

## 9. Original review plan after the first attempt

**Goal:** Solve LC 128 again, without opening this file or my previous solution.

**Target:** Derive and implement the O(n) HashSet algorithm independently within 20 minutes.

**What to check:** Can I identify the sequence-starting condition without being prompted?

**Current assessment:** Understood the algorithm and implemented it after receiving three conceptual hints. Not yet independently solved.

## 10. Revision #2 - December 24, 2026

**File at the time:** `Solution_2026.java` (subsequently updated by the December 27 revision #3 submission)  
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

Those were the edits recorded for the December 24 version. The file was later updated for revision #3; the current pushed implementation is documented in section 12. Earlier attempt history remains recoverable from Git.

**Cases to test:** duplicates `[1, 1, 1, 2, 3, 4]` -> 4; empty `[]` -> 0; extremes `[Integer.MIN_VALUE, Integer.MAX_VALUE]` -> 1; top boundary `[Integer.MAX_VALUE-1, Integer.MAX_VALUE]` -> 2.

## 11. Review plan recorded after revision #2

**Earliest:** At least one full day after the December 24 attempt.  
**Goal:** Implement the entire O(n) solution independently, including duplicates and integer boundaries, without reopening this file.  
**Track:** Start/end time, any hints requested, and whether the final implementation needed corrections.

## 12. Revision #3 - December 27, 2026 (consolidated learning log)

**Attempt:** Third spaced Java coding attempt, after revision #2 on December 24.  
**Submission and committed file:** I submitted the final implementation in chat under the name `Solution_Practice_2026` in the `rev1` package, then pushed it under the existing class name [`Solution_2026.java`](Solution_2026.java). The connected GitHub integration **verified the actual current `main` branch contents on December 27**, including the corrected minimum-start and maximum-boundary conditions. The Java code was not edited by the assistant in GitHub.  
**Duration:** Not recorded.  
**Initial algorithm recall:** Independent. **Final code:** Correct after guided edge-case and performance corrections.  
**Mastery:** Not yet a fully independent end-to-end delayed implementation; one more cold coding revision is worthwhile.

### A. What I independently reconstructed before receiving feedback

My initial Java implementation built a `HashSet<Integer> seen`, initialized `longest = 0`, returned 0 for null input, identified sequence starts by checking if `num - 1` was absent, and extended each sequence by increasing `count`. The main example `{6,100,4,200,1,3,2,5,7}` gives **7**. I did not require a hint to reconstruct the HashSet approach or to begin coding.

However, my first submission's second loop iterated `nums` rather than `seen`, and its arithmetic did not protect the integer boundaries. Those corrections came **after review**, not from my unaided initial solution.

### B. Actual changes, feedback and misunderstandings, in order

1. **Duplicate-work performance.** I initially searched for starts using `for (int i = 0; i < nums.length; i++)`. If the same start occurs many times, the same long sequence can be scanned repeatedly (up to O(n²) work). **Reviewer suggestion:** iterate distinct values with `for (int num : seen)`. I applied this change. This was the same class of mistake discussed in earlier revisions; preserve that recurrence rather than recording it as an independently discovered fix.

2. **Incorrect exclusion of `Integer.MIN_VALUE`.** An intermediate version used:
   ```java
   if (num != Integer.MIN_VALUE && !seen.contains(num - 1)) {
   ```
   It excluded every sequence beginning at the minimum possible `int`; for `{Integer.MIN_VALUE, Integer.MIN_VALUE + 1}`, it could return 0 instead of 2. The reviewer supplied the correction:
   ```java
   if (num == Integer.MIN_VALUE || !seen.contains(num - 1)) {
   ```
   I later explained the intuition in my own words: **`Integer.MIN_VALUE` is already the smallest `int`; there is no valid smaller `int` to look for.** Subtracting 1 wraps to `Integer.MAX_VALUE`, which is not a genuine predecessor. Because `||` short-circuits, the subtraction is not evaluated for `MIN_VALUE`.

3. **Insufficient maximum guard.** My next version used:
   ```java
   if (num != Integer.MAX_VALUE && seen.contains(num + count)) {
   ```
   This protects only when `num` is exactly MAX. A smaller `num` plus a growing `count` can still overflow. The reviewer explicitly provided:
   ```java
   if ((long) num + count <= Integer.MAX_VALUE && seen.contains(num + count)) {
   ```
   **Meaning:** First calculate the candidate as a `long` and verify that it is representable by an `int`. Only then perform the `HashSet` lookup. Java short-circuits the right side of `&&` when the boundary check fails. The `(long)` cast must occur **before** addition.

4. **Learning walkthrough, then an operator typo.** I asked for a complex example showing exactly why overflow matters. I understood that a value **strictly greater than** MAX cannot exist in an `int[]`; `Integer.MAX_VALUE` *itself* is valid and can appear. I briefly transcribed the guard with `>` instead of `<=` in an intermediate submission, so even `{1,2,3,4}` would incorrectly return 1. After the reviewer pointed this out, my final submission used `<=`. Do not count that operator correction as independent.

### C. Boundary walkthrough I wanted to understand

A deliberately mixed input, **without 13**, is:

```java
int[] nums = {
    Integer.MAX_VALUE - 2, Integer.MIN_VALUE + 1,
    12, Integer.MAX_VALUE, Integer.MIN_VALUE,
    14, Integer.MAX_VALUE - 1
};
```

```text
Valid sequences:

MAX-2 -> MAX-1 -> MAX   : length 3
MIN   -> MIN+1          : length 2
12                       : length 1
14                       : length 1

Correct result: 3

Wrong, overflow-joined "sequence":
MAX-2 -> MAX-1 -> MAX -> MIN -> MIN+1  : false length 5
```

Starting at `num = MAX - 2`, when `count = 3`:
- `(long) num + count = 2147483648L`, which is **greater than MAX**. Stop; there is no representable next `int`.
- Ordinary `int` addition `num + count` instead wraps to `MIN`. Because MIN is in the set, an unguarded lookup would falsely connect the positive and negative sequences.

**My own follow-up observation:** If the original illustration had included `12,13,14`, removing `13` would **still give answer 3**, because the `MAX-2,MAX-1,MAX` sequence alone has length 3. The reviewer confirmed this conclusion. That inference and my explanation of why MIN has no valid predecessor were my own understandings after the guided example.

### D. Final method submitted in chat and pushed as `Solution_2026.java`

```java
public int longestConsecutive(int[] nums) {
    HashSet<Integer> seen = new HashSet<>();
    int longest = 0;

    if (nums == null) {
        return 0;
    }

    for (int i = 0; i < nums.length; i++) {
        seen.add(nums[i]);
    }

    for (int num : seen) {
        if (num == Integer.MIN_VALUE || !seen.contains(num - 1)) {
            int count = 1;

            while (true) {
                if ((long) num + count <= Integer.MAX_VALUE
                        && seen.contains(num + count)) {
                    count++;
                } else {
                    break;
                }
            }
            longest = Math.max(longest, count);
        }
    }

    return longest;
}
```

**Why O(n) expected time:** The set contains each distinct number once. We scan a sequence only at its true start, and each distinct number belongs to at most one scanned run. Average set operations are O(1); space is O(n). The `long` addition is safe here and avoids false adjacency across the signed-int wraparound.

**Java verification on December 27, 2026:** After reading the current GitHub [`Solution_2026.java`](Solution_2026.java), an isolated copy of that implementation was compiled with **OpenJDK 21**. It passed **12 explicit test arrays, a null input, and 10,000 seeded randomized arrays**, each compared with an independent `TreeSet`-based reference implementation using overflow-safe long arithmetic. The submitted `main` example printed `7`. **The pushed source was independently inspected, but the repository's full build/test suite was not run.**

### E. Comparison with my 2017 archive (read only after revision #3 submission)

- [`LongestConsecutiveSequence_LC128_Linear_1.java`](LongestConsecutiveSequence_LC128_Linear_1.java): The preserved version uses a queue and a `visited` set, growing in both directions from each unseen value. The 2026 implementation instead scans forward only from sequence starts, without a queue. Its 2017 `current+1`/`current-1` operations do not explicitly guard `int` wraparound.
- [`LongestConsecutiveSequence_LC128_EvenBetter_SpaceOptimized_2.java`](LongestConsecutiveSequence_LC128_EvenBetter_SpaceOptimized_2.java): The archived alternative removes numbers from the set as they are visited and grows both directions. It also modifies elements of its input array as it searches. The final 2026 method leaves the input intact and handles both integer boundaries explicitly.
- [`HashtableApproach_DidNotRevise_3.java`](HashtableApproach_DidNotRevise_3.java): Another archived solution merges HashMap sequence lengths at the boundaries. It was **not independently reconstructed** in this revision. Don't interpret the existence of several 2017 methods as current 2026 mastery.

### F. Next scheduled study activities - distinct revision types

- **Markdown-note review:** Deliberately revisit this file, the diagrams, and especially the repeating duplicate-performance mistake and the two overflow checks. Suggested target: **December 28**. Mark the actual review date only when it happens; reading these notes is not coding revision #4.
- **Coding revision #4:** Suggested **December 29-30**, or later, and **at least 24 full hours after the actual December 27 coding attempt**. Reconstruct Java without looking at this file immediately beforehand. If this file was reviewed a day or two earlier, record that notes exposure honestly. Aim for independent duplicate handling and boundary checks, correct on the first submission.

**Outcome at end of December 27:** The latest corrected code is pushed as `Solution_2026.java` and passes the isolated Java verification above. The core algorithm was recalled independently, but the duplicate-performance and `int` boundary corrections were guided. End-to-end independent mastery remains to be demonstrated in a later spaced coding revision. **The notes review is scheduled, not yet completed.**
