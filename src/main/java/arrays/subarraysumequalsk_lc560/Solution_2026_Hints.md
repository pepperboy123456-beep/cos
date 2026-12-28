# LC 560 - Subarray Sum Equals K: 2026 Revision Notes

**Problem:** Count nonempty contiguous subarrays whose elements sum to `k`.  
**First attempt:** December 21, 2026 (previously discussed with guidance).  
**Coding revision #2:** December 28, 2026; more than 24 hours after the first attempt.  
**Latest user-submitted code:** [`Solution_2026.java`](Solution_2026.java), shared in chat and **pushed to `main` on December 28, 2026** (commit `8d59316f`). The GitHub version was verified after the push; the assistant did not edit the Java file.  
**Revision outcome:** Correct final Java implementation **after conceptual hints and two guided corrections**. **Not independently mastered end to end.**  
**Elapsed time:** Not recorded.  
**Complexity:** O(n) expected time, O(n) space.  
**Markdown study review:** Not yet performed as a separate study activity; creating this log is not a notes-review session.

## 1. How I began this revision: could not remember the algorithm

I said: **"I actually can't remember this at all."** I ruled out sorting because it destroys the original contiguity relationships. I also questioned how ordinary two pointers could handle arbitrary subarray lengths.

I initially dismissed a HashMap because this did not resemble two-sum: I thought there was **no individual-element complement** to find.

That last assumption was the critical misunderstanding. The complement here is **an earlier cumulative sum**, not another array element.

**Independence attribution:** I did **not** recall the prefix-sum/HashMap technique unaided at the start of revision #2. The assistant first challenged my HashMap assumption with a guiding example.

## 2. Hint #1: every index can be a subarray endpoint

I was shown `[2, 1, 3, 2, 4]`, `k = 5`, and asked what prior information would help if the running sum at index 3 is 8.

I then independently articulated the useful representation **after that prompt**:

- Save the cumulative sum while traversing.
- A sum between two boundaries is a difference of cumulative sums.
- If the current running sum is 8 and I need a subarray sum of 5, look for an earlier cumulative sum of **3**.

I said that **every index should be treated as a possible end of a valid subarray**. This was my own follow-up reasoning after the conceptual prompt.

The precise zero-based formula, using `P[t]` to mean the sum of elements **before** index `t`, is:

```text
Subarray nums[i ... j] = P[j + 1] - P[i]

Want: P[j + 1] - P[i] = k

Therefore: P[i] = P[j + 1] - k
```

Each contiguous subarray has one unique start and one unique end, so processing every end and counting all qualifying earlier prefix sums counts every answer exactly once.

## 3. Hint #2: why we need frequencies, not just a boolean or one index

The assistant then asked how many valid subarrays can end at the same position, using `[2, 0, 0, 5]`, `k = 5`.

```text
index:           0     1     2     3
nums:            2     0     0     5
prefix after:    2     2     2     7

Subarrays ending at index 3:
   [5]                 => 5
   [0, 5]              => 5
   [0, 0, 5]           => 5

Required earlier prefix: 7 - 5 = 2
Prefix sum 2 appeared THREE times.
Therefore THREE valid starts for this endpoint.
```

A `HashMap<prefixSum, frequency>` counts all those starts in expected O(1) time for each endpoint. Storing only whether a sum exists, or only its most recent index, would miss answers.

### The insight I particularly wanted saved

> **Whenever an intervening sequence sums to zero, the cumulative sum repeats.**

Two common ways that happens:

1. **Zeros:** `[2, 0, 0]` produces cumulative sums `[2, 2, 2]`.
2. **Positive and negative values cancel:** `[2, 3, -3]` produces cumulative sums `[2, 5, 2]`.

I initially thought multiple qualifying starts could occur **only because of zeros**. The assistant corrected that with a positive/negative cancellation example. I then explicitly asked to preserve this insight in the Markdown file.

### Cancellation illustration: `[2, 3, -3, 5]`, `k = 5`

```text
index:           -     0     1      2     3
element:         -     2     3     -3     5
prefix sum:      0     2     5      2     7
                       ^            ^
                repeated prefix 2

At endpoint index 3:
  current running sum = 7
  needed earlier prefix = 7 - 5 = 2
  two earlier occurrences -> two subarrays ending here:
      nums[1..3] = [3, -3, 5]
      nums[3..3] = [5]
```

**Important distinction:** There are **two** valid subarrays *ending at index 3*, but **three** valid subarrays *in the whole array*, because `[2, 3]` also sums to 5 and ends earlier. An earlier chat test suggestion incorrectly labeled the total as 2; testing corrected that expected total to **3**.

## 4. My first Java draft: central algorithm correct, two mistakes

I wrote the main loop myself, using `Hashtable<Integer, Integer>`:

```java
int running = 0;
for (int i = 0; i < nums.length; i++) {
    running += nums[i];
    int surplus = running - k;
    if (table.contains(surplus)) {
        results += table.get(surplus);
    }
    table.put(running, table.getOrDefault(running, 0) + 1);
}
```

**What I got right:** cumulative sum, the `running - k` lookup, frequency accumulation, processing each end, and **looking up before recording the current prefix**. These were part of my own submitted Java after hints about the algorithm.

### Actual mistake A - `Hashtable.contains()` checks values, not keys

My first draft used:

```java
if (table.contains(surplus)) {
```

The reviewer asked what `contains()` checks. I corrected it to:

```java
if (table.containsKey(surplus)) {
```

This was a guided Java API correction, not something I caught before review.

### Actual mistake B - missing the empty prefix `0 -> 1`

Even with `containsKey`, my first draft returned **1** rather than **2** for `nums = [1, 1, 1]`, `k = 2`. It missed the solution `[1, 1]` **starting at index 0**.

I suspected the bug might involve inserting into the table **before** checking the surplus. The reviewer explained that the existing **lookup-before-insertion order was correct**, then asked what the cumulative sum was before reading any array elements.

I responded: **"ah, I see initialize hashtable with 0:1"**.

The minimal fix was:

```java
Hashtable<Integer, Integer> table = new Hashtable<>();
table.put(0, 1);
```

The empty prefix has sum 0 and exists once. This allows `running == k` to contribute a valid subarray starting at index 0 without extra branching.

**Independence attribution:** I supplied the `0 -> 1` fix in my own words **after** the assistant's empty-prefix question.

## 5. Final Java implementation I submitted on December 28

```java
public int subarraySum(int[] nums, int k) {
    Hashtable<Integer, Integer> table = new Hashtable<>();
    table.put(0, 1);
    int results = 0;

    int running = 0;
    for (int i = 0; i < nums.length; i++) {
        running += nums[i];

        int surplus = running - k;
        if (table.containsKey(surplus)) {
            results += table.get(surplus);
        }

        table.put(running, table.getOrDefault(running, 0) + 1);
    }
    return results;
}
```

**Status:** This is the user's own implementation, **not an assistant rewrite**. Verified on GitHub `main` on December 28, 2026. The Java file was pushed by the user, without assistant changes.

### The invariant and correctness argument

At the start of each iteration, the table contains frequencies of **all prefix sums from before the current element**, including the empty prefix. After updating `running`, every matching earlier prefix `running - k` identifies one valid contiguous subarray ending here. Add the entire frequency, then store the new running sum for future endpoints.

**Why lookup before insertion?** A subarray must be nonempty. In particular for `k = 0`, inserting the current prefix first could count the current prefix paired with itself, an invalid length-zero subarray.

### Follow-up question I asked after submitting correct Java: does order actually matter?

I suspected it might not. After an explicit counterexample, I reformulated the idea in my own words: **"is it because you otherwise also include the current number in the combinations to remove?"** This was a post-solution understanding, not a new independent discovery.

More precisely, inserting the current prefix before searching lets us subtract **the entire prefix, including the current element**, from itself. That invents an empty subarray:

```text
nums = [0], k = 0

Initially: table = {0:1}    // empty prefix
At index 0: running = 0

WRONG order: insert running first -> table = {0:2}
             lookup surplus=0 -> adds 2, but there is only 1 nonempty subarray.

RIGHT order: lookup surplus=0 -> adds 1 ([0]);
             then insert running for future endpoints.
```

An even starker case is `nums = [3, 4], k = 0`: inserting before lookup would fabricate `3 - 3 = 0` and `7 - 7 = 0` despite **no nonempty zero-sum subarray**.

**Rule to remember:** At the point of lookup, the frequency table contains **only earlier prefixes**; the current prefix becomes available for *future* endpoints. The order is necessary when `k = 0`. When `k != 0`, the newly inserted running sum cannot equal `running - k`, so this specific false self-match does not arise.

**Time:** O(n) expected; each iteration performs expected O(1) table work.  
**Space:** O(n) in the worst case for distinct prefix sums.  
**Java cleanup only:** `Hashtable` is correct but synchronized unnecessarily for this single-threaded algorithm; `HashMap` is the usual interview choice. The submitted file also imports `HashMap` and `Map` without using them. Neither issue affects correctness.

## 6. Verification performed after final chat submission

On December 28, the assistant **compiled an isolated copy of the user-submitted code with OpenJDK 21**, ran the user's `main` example (printed `2`), and passed **9 directed tests plus 10,000 seeded randomized comparisons** against a brute-force enumerator. This was a standalone compilation, **not a GitHub repository build**.

| Input | k | Total expected |
| --- | ---: | ---: |
| `[1, 1, 1]` | 2 | 2 |
| `[2, 0, 0, 5]` | 5 | 3 |
| `[2, 3, -3, 5]` | 5 | **3** |
| `[1, -1, 0]` | 0 | 3 |
| `[0, 0, 0]` | 0 | 6 |
| `[1]` | 1 | 1 |
| `[]` | 0 | 0 |

The full directed suite additionally covered negative values; the random suite used arrays of length 0-12 with signed small integers.

## 7. Comparison with the existing archived-repository `Solution.java`

The repository contains [`Solution.java`](Solution.java) in this folder. **Git history shows it was added on December 21, 2026**, so it must **not** be presented as the original 2017 solution.

| | My December 28 revision #2 | Repository `Solution.java` added December 21 |
| --- | --- | --- |
| Technique | Running prefix and frequency map | Same |
| Map | `Hashtable<Integer,Integer>` | `Map<Integer,Integer>` backed by `HashMap` |
| Seed | `put(0,1)` after guided correction | `put(0,1)` |
| Count lookup | `containsKey` then `get` | `getOrDefault(target,0)` |
| Loop | Indexed | Enhanced for-loop |
| Asymptotic complexity | O(n) expected time, O(n) space | Same |

Both methods implement the same correct algorithm. The repository version is slightly more concise and avoids `Hashtable` synchronization; the current version is still valid. **No verified 2017 LC560 implementation was identified for a historical comparison.**

## 8. Spaced-revision plan: code recall and Markdown study are different

**Coding revision #2 completed:** December 28, 2026, with conceptual and corrective hints. A corrected code submission later in the same conversation is part of **the same revision #2**, not a separate spaced attempt.

**Next dedicated Markdown-note review (Mode B):** Suggested December 29. Revisit the repeated-prefix diagram, `0 -> 1` initialization, and lookup-before-insertion invariant. Record the **actual** review date when performed; merely writing these notes does not count.

**Coding revision #3 (Mode A):** Earliest **at least 24 full hours after the December 28 attempt**; suggested **December 30-31** after the notes review, with notes exposure recorded accurately. Do not show this file or the solution before the attempt.

**Target:** Independently produce a fully correct O(n) Java solution in **10-15 minutes**, including zero, negative, overlapping, and index-0 cases. Record elapsed time, all hints requested, and whether any fixes were needed. **Do not count revision #2 as independently mastered.**
