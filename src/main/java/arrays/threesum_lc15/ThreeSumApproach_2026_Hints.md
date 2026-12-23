# LC 15 - 3Sum: HashTable Approach

**Difficulty:** Medium
**Status:** Solved with hints
**Java file:** `ThreeSumApproach_2026.java`
**Initial attempt:** December 2026
**Revision 1:** Not attempted
**Revision 2:** Not attempted
**Revision 3:** Not attempted

## Problem

Find all unique triplets [a, b, c] such that a + b + c == 0, each element comes from a distinct index, and duplicate triplets are not returned.

Example: `[-4, -1, -1, 0, 1, 2]` -> `[[-1, -1, 2], [-1, 0, 1]]`.

## My initial thinking

I treated 3Sum as a variation of Two Sum:

1. Fix `nums[i]`.
2. Iterate over `nums[j]`.
3. Calculate `remaining = -(nums[i] + nums[j])`.
4. Use a hash-based lookup to find the complement.

My first idea involved a HashSet of values, but this left an important question: how do I ensure the matching value comes from a third, distinct index?

## Key idea I developed: value -> index

I suggested storing numbers with their indices rather than only storing values. We refined this to a single Hashtable containing each value's **last index**:

~~~java
Hashtable<Integer, Integer> map = new Hashtable<>();

for (int i = 0; i < nums.length; i++) {
    map.put(nums[i], i);
}
~~~

Repeated values overwrite earlier indices, so the table remembers the last occurrence.

For each pair `i < j`:

~~~java
int remaining = -(nums[i] + nums[j]);
Integer lastIndex = map.get(remaining);

if (lastIndex != null && lastIndex > j) {
    // Valid three distinct indices: i < j < lastIndex
}
~~~

### Why `lastIndex > j`?

We already know `i < j` from the loops. Requiring `lastIndex > j` gives `i < j < lastIndex` and ensures three distinct indices.

I asked why not simply use:

~~~java
lastIndex != i && lastIndex != j
~~~

That also tests index distinctness, but it can revisit combinations in different index orders. Requiring a later index gives a consistent order.

**Important:** Neither condition alone prevents duplicate triplets *by value*. Different index combinations can contain the same values.

## Duplicate handling - hint needed

My first full solution found valid triplets but could return duplicate triplets. I asked for the duplicate-checking syntax directly.

We used a set of sorted three-element lists:

~~~java
HashSet<List<Integer>> uniqueTriplets = new HashSet<>();

Collections.sort(sol);

if (!uniqueTriplets.contains(sol)) {
    uniqueTriplets.add(sol);
    output.add(sol);
}
~~~

For example, [1, -1, 0] and [-1, 0, 1] both become [-1, 0, 1] when sorted.

I specifically preferred the explicit `contains()` check over relying on the boolean return value of `HashSet.add()`.

## Loop boundaries

~~~java
for (int i = 0; i < nums.length - 2; i++) {
    for (int j = i + 1; j < nums.length; j++) {
        // Calculate complement and check lastIndex > j
    }
}
~~~

- The outer loop stops before the final two indices because we need three elements.
- The inner loop can run through the last index; `lastIndex > j` determines whether a valid third element exists.
- A late `j` simply cannot pass that condition.

## Final algorithm

1. Build a Hashtable mapping each number to its last index.
2. Enumerate pairs `i < j`.
3. Calculate the complement.
4. Look it up and require `lastIndex > j`.
5. Sort the three values.
6. Add the triplet only if it is not already in the HashSet.

## Complexity

- **Time:** O(n²) expected, assuming average constant-time hash operations. Sorting three values is O(1).
- **Auxiliary storage:** O(n) for the Hashtable, plus up to O(n²) for the deduplication set and output.

## Comparison with my 2017 implementation

Old file: `Aftab_PrintsDuplicatesAlsoSoDoesNotAnswerTheQuestion.java`.

In 2026 I independently rediscovered essentially the same idea from 2017:

- Store the last index of each value in a Hashtable.
- Fix two numbers using nested loops.
- Find the needed complement.
- Require the complement index to be greater than `j`.

My 2017 code included this observation:

~~~java
// if(remIndex != i && remIndex != j) // not good enough
~~~

The original file's name recorded the remaining weakness: it printed duplicate triplets. In 2026, I completed that approach with sorted-triplet deduplication using a HashSet.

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

- Values in a lookup table do not automatically prove the indices are distinct.
- A last-index map makes the later-third-index condition easy to check.
- Index distinctness and *value-level* triplet deduplication are different problems.
- Sorting a triplet provides a canonical representation.
- I should be able to write the Java HashSet syntax without help next time.

## Spaced revision history

A revision counts only after **at least one full day** since the prior attempt. No peeking at old code or hints before the attempt.

| Attempt | Date | Time | Hints | Independent? |
| --- | --- | --- | --- | --- |
| Initial | Dec 2026 | Not recorded | Yes | No |
| Revision 1 | | | | |
| Revision 2 | | | | |
| Revision 3 | | | | |

### Questions for revision

1. Can I derive this approach without looking at the 2017 code?
2. Why does `lastIndex > j` guarantee distinct indices?
3. Why do valid indices not imply a unique triplet by value?
4. Can I implement deduplication without syntax hints?
5. Can I explain expected time and auxiliary space precisely?

**Goal:** Reconstruct and implement independently, without hints.

**Beyond 2017:** Compare this with sorted two pointers and explain why two pointers generally uses less working memory.
