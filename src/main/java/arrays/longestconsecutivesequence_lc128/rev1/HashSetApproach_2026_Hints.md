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