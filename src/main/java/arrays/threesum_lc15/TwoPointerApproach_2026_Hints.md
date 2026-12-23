# LC 15 - 3Sum: Two-Pointer Approach

**Difficulty:** Medium
**Status:** Solved with hints
**Java file:** `TwoPointerApproach_2026.java`
**Initial attempt:** December 2026
**Revision 1:** Not attempted
**Revision 2:** Not attempted
**Revision 3:** Not attempted

## Problem

Find all unique triplets whose elements sum to zero.

Example: `[-4, -1, -1, 0, 1, 2]` -> `[[-1, -1, 2], [-1, 0, 1]]`.

## How I approached it

After finishing the Hashtable solution, I implemented the sorted two-pointer variation:

1. Sort the array.
2. Fix the first number, `nums[i]`.
3. Set `left = i + 1` and `right = nums.length - 1`.
4. Evaluate the sum and move the appropriate pointer.

The fundamental logic came naturally:

- Sum < 0: move `left` forward.
- Sum > 0: move `right` backward.
- Sum == 0: record the triplet.

I needed hints to finish the Java implementation correctly.

## Mistake 1 - Java sorting syntax

I initially wrote `nums.sort()`. Primitive Java arrays do not have that instance method.

Correct:

~~~java
import java.util.Arrays;
Arrays.sort(nums);
~~~

## Mistake 2 - Infinite loop on a match

My first `sum == 0` branch appended the triplet but did **not** move the pointers. That would process the same triplet forever.

Correction:

~~~java
output.add(sol);
left++;
right--;
~~~

**Rule:** The two-pointer loop must make progress on every iteration.

## Mistake 3 - Duplicate fixed values

At first I didn't skip repeated values of `nums[i]`. If the fixed number is repeated, the same value-triplets can be generated again.

Correction at the beginning of the outer loop:

~~~java
if (i > 0 && nums[i] == nums[i - 1]) {
    continue;
}
~~~

This works because the array is sorted.

## Mistake 4 - Duplicates after recording a triplet

Even if the fixed number is unique, repeated left and right values can produce duplicate triplets.

For example: `[-2, 0, 0, 2, 2]`.

After finding a valid triplet:

~~~java
left++;
right--;

while (left < right && nums[left] == nums[left - 1]) {
    left++;
}

while (left < right && nums[right] == nums[right + 1]) {
    right--;
}
~~~

## A key question I asked: Why increment before the while loop?

I asked whether we could replace `left++` followed by the duplicate-skip loop with just:

~~~java
while (left < right && nums[left] == nums[left - 1]) {
    left++;
}
~~~

No. If the current value differs from the previous value, that loop doesn't execute, and `left` stays where it is. In a matching-sum branch this can lead to an infinite loop.

**Mental model: advance at least once, then skip duplicates.**

The same idea applies symmetrically to `right`.

## Another question: Can we skip duplicates in nonzero branches?

I suggested skipping duplicate left values immediately when the sum is negative:

~~~java
if (sum < 0) {
    left++;
    while (left < right && nums[left] == nums[left - 1]) {
        left++;
    }
}
~~~

And duplicate right values when the sum is positive:

~~~java
else if (sum > 0) {
    right--;
    while (left < right && nums[right] == nums[right + 1]) {
        right--;
    }
}
~~~

**Yes, both are safe**, because repeating the same value doesn't change the sum while the other pointers remain fixed.

But these checks in the nonzero branches are **optional**. Skipping duplicate fixed values and skipping after a valid match are sufficient to avoid duplicate output triplets.

## Final algorithm

1. Sort the input.
2. Loop over potential fixed values through `i < nums.length - 2`.
3. Skip duplicate fixed values.
4. Set `left = i + 1` and `right = nums.length - 1`.
5. While `left < right`, compute the sum:
   - Negative: advance left.
   - Positive: decrement right.
   - Zero: record triplet, advance both, then skip adjacent duplicate values.
6. Optionally skip duplicates on the negative/positive paths too.

There is no need for a HashSet of triplets.

## Why moving pointers is safe

Sorting is the key:

- Moving `left` right cannot decrease the sum.
- Moving `right` left cannot increase the sum.
- If the sum is too small, decreasing `right` cannot help, so increase `left`.
- If the sum is too large, increasing `left` cannot help, so decrease `right`.

For each fixed `i`, the two pointers explore possibilities in linear time instead of enumerating every pair.

## Complexity

- **Time:** O(n²), including O(n log n) sorting.
- **Auxiliary space:** Sorting implementation dependent; O(log n) is a common stack-space estimate for Java's primitive-array sorting, excluding returned triplets.
- No O(n) hash table or deduplication set is required.

## Comparison with my 2017 implementation

Old file: `Solution.java`.

The 2017 two-pointer solution was **already correct**. It had:

- Sorting and a fixed first number.
- Two pointers with correct sum-based movement.
- Duplicate skipping for the fixed number.
- Duplicate skipping after finding each triplet.

The 2017 version was also a little more concise: it did **not** skip duplicates in the nonzero-sum branches, which is perfectly valid.

Its outer loop ran to the end of the array rather than stopping at `length - 2`; that is harmless because `low < high` fails when fewer than three elements remain.

**2026 improvement:** I spent time understanding exactly *why* the pointer and duplicate logic works, and which checks are essential versus optional. The implementation was completed with hints, so this is not yet independent mastery.

## Tests to remember

~~~text
[-4,-1,-1,0,1,2] -> [[-1,-1,2],[-1,0,1]]
[0,0,0,0]       -> [[0,0,0]]
[-2,0,0,2,2]    -> [[-2,0,2]]
[1,2,-2,-1]     -> []
[]              -> []
~~~

Also test arrays of length 1 and 2.

## What I want to retain

- A sorted array makes directional pointer movement meaningful.
- Every while-loop iteration must advance at least one pointer.
- On a valid match, move **both** pointers.
- Skip duplicate fixed values.
- First move a pointer; then skip repeated values.
- Duplicate skipping when the sum is nonzero is an optional optimization.
- I should be able to explain correctness, not merely reproduce code.

## Spaced revision history

Revisions must happen **at least one full day apart**. No looking at the 2017 or 2026 code first.

| Attempt | Date | Time | Hints | Independent? |
| --- | --- | --- | --- | --- |
| Initial | Dec 2026 | Not recorded | Yes | No |
| Revision 1 | | | | |
| Revision 2 | | | | |
| Revision 3 | | | | |

### Questions for revision

1. Can I recognize the sorting + two-pointer pattern on my own?
2. Can I write the code without seeing either prior version?
3. Can I justify each pointer movement?
4. Can I implement duplicate skipping without help?
5. Why must `left++` occur before the duplicate-skip loop?
6. Can I handle repeated zeros and duplicate-heavy arrays?
7. Can I analyze time and space precisely?

**Goal:** Solve independently within 25 minutes, including tests and explanation.

**Beyond 2017:** Prove why pointer movement doesn't miss a valid triplet, and transfer the pattern to unfamiliar problems such as 3Sum Closest and 4Sum.
