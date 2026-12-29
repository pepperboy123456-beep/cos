# LC128 - Longest Consecutive Sequence | Learning and revision notes

**Problem:** Given an unsorted `int[]`, return the length of the longest run of consecutive *values*. Duplicates count once. Target average **O(n) time**.

**Java source:** [`Solution_2026.java`](Solution_2026.java) - the latest corrected Java implementation (not reproduced here).  
**First attempt:** December 21, 2026. **Coding revision #2:** December 24. **Coding revision #3:** December 27.  
**Latest deliberate Markdown-study revision:** **December 29, 2026** (completed, not a coding revision).  
**Current mastery:** Main idea and the previously troublesome safeguards were recalled in spoken review; final Java implementation on Dec 27 required guided corrections. **End-to-end cold Java mastery is still unverified.**  
**Duration:** Not recorded for the coding attempts or the December 29 notes review.  
**Current Java complexity:** Expected O(n) time, O(n) space.

## 1. Problem refresher - vary examples between revisions

```text
Input:  [18, 13, 16, 14, 90, 15, 17]
Output: 6   (13, 14, 15, 16, 17, 18)

Input:  [42, 44, 43, 44, 41, 6]
Output: 4   (41, 42, 43, 44)

Input:  [Integer.MIN_VALUE, Integer.MIN_VALUE + 1,
         Integer.MAX_VALUE - 1, Integer.MAX_VALUE]
Output: 2   (the two separate pairs are NOT one sequence)
```

**Study preference updated December 29:** Do not repeatedly use familiar example arrays when presenting this problem or testing delayed recall. Fresh numbers help distinguish genuine memory of the *reasoning* from pattern recognition. Historical examples below remain only where needed to document an actual mistake.

## 2. How I learned the approach

### Initial idea, December 21 - order-dependent HashMap

My first instinct was a HashMap recurrence, `map[num] = map[num - 1] + 1`, interpreted as the sequence length ending at `num`. That is not generally correct for **unsorted input** because a later smaller value does not update previously computed larger values.

Example: `[6, 7, 5]` yields local lengths 1, 2, 1 using this naive single pass, missing the real sequence length 3. I later asked whether the idea could work with sorted input: yes, with duplicate handling, but sorting costs O(n log n). A more advanced O(n) boundary-merging HashMap technique exists in the archive; I have **not** independently reconstructed it in 2026.

### Original conceptual hints received

1. **Store all numbers before counting** in a `HashSet` so lookups do not depend on input order.
2. **Count only from a sequence beginning**, a number whose predecessor does not exist. Otherwise you rescan the same run repeatedly.
3. **No separate length HashMap is required.** From each beginning, count forward while successors exist, then update the global longest length.

These hints were given in the first learning cycle. Do not relabel the original approach as independently discovered merely because later revisions recall it.

## 3. The crucial O(n) invariant - unique values and starts

```text
Set: {31, 32, 33, 34, 78}

31: predecessor 30 absent -> count 31, 32, 33, 34 => length 4
32: predecessor 31 exists -> skip
33: predecessor 32 exists -> skip
34: predecessor 33 exists -> skip
78: predecessor 77 absent -> length 1
```

**Two distinct duplication risks:**
- Scanning every value as a starting point would recount prefixes of the same run.
- Even with the correct start test, **iterating the original array** can restart that same run for every duplicate copy of its first number. An input with many repeated copies of a start followed by a long run can make this O(n²).

Iterate `for (int num : seen)`, **not** `for (... nums ...)`, when finding beginnings. Each distinct number belongs to at most one counted run. HashSet membership and insertion are expected O(1), giving expected O(n) total time.

## 4. Actual mistakes and fixes across three coding attempts

### First implementation - December 21

- **Empty input:** Initially `maxCount = 1`, which incorrectly reports 1 for an empty array. The fix is an initial longest length of **0**.
- **Duplicate performance:** Initially iterated `nums` instead of the distinct set to find starts. Review identified the repeated-work problem.
- The core HashSet technique was implemented after the conceptual hints in Section 2.

### Coding revision #2 - December 24

I independently recalled the HashSet + sequence-start approach, wrote Java before receiving feedback, and handled null/empty input; duration unrecorded. **Two corrections were guided after the submission:**

1. **Repeated duplicate-work error:** The loop again scanned `nums` despite having populated a set. Reviewer prompted a loop over the set, essential for the average O(n) complexity claim.
2. **Integer boundaries:** Java `int` arithmetic wraps: `MIN_VALUE - 1 == MAX_VALUE` and `MAX_VALUE + 1 == MIN_VALUE` under two's-complement overflow. The reviewer supplied boundary-safe predecessor and successor logic.

This was an actual spaced Java attempt, but **not** an independently correct final implementation.

### Coding revision #3 - December 27

I again recalled the core HashSet/start algorithm without an initial hint. My first code still traversed `nums` for starts and lacked integer safeguards. Guidance and fixes, in sequence:

1. **Duplicate performance repeated a third time.** I changed iteration to unique `HashSet` elements after feedback.
2. **Accidentally excluded `Integer.MIN_VALUE`:** I tried:
   ```java
   if (num != Integer.MIN_VALUE && !seen.contains(num - 1))
   ```
   This skips the valid sequence starting at MIN. Reviewer correction:
   ```java
   if (num == Integer.MIN_VALUE || !seen.contains(num - 1))
   ```
   Here MIN is **automatically a valid start**; the `||` short-circuit avoids subtraction.
3. **The first MAX guard was insufficient.** I checked whether the *start* `num != Integer.MAX_VALUE` before testing `num + count`. But `count` grows, so the *candidate successor* can overflow even if the start is not MAX. Reviewer supplied the safer range check:
   ```java
   (long) num + count <= Integer.MAX_VALUE
   ```
   Evaluate this **before** the normal `int` set lookup, with the `long` cast **before** addition. This is the pattern used in the current saved Java.
4. I briefly transcribed the boundary comparison as `>` instead of `<=`. Feedback caught this operator error; I corrected it.
5. In discussion I recognized that MAX itself is a **valid last value**, but an increment *past* MAX is not. I also independently noticed that removing a small number from an example could leave its maximum sequence length unchanged because a different longer run still existed.

**Outcome:** Correct [`Solution_2026.java`](Solution_2026.java) was pushed by me. No entire implementation needs to appear in Markdown. The final code achieved correctness **after** feedback, so this remains a guided coding revision.

### Overflow walkthrough (understand this; do not memorize its exact numbers)

```text
Valid separate runs:
  MAX-2 -> MAX-1 -> MAX    (length 3)
  MIN   -> MIN+1          (length 2)

Invalid overflow join:
  MAX -> MIN   [NOT consecutive]
```

For a start `MAX - 2` and a growing `count = 3`, the mathematical successor is MAX + 1, which is outside Java's `int` range. An ordinary `int` addition wraps to MIN; if MIN exists in the set, an unguarded membership test would falsely extend the run.

**Alternative implementation idea (not the version presently pushed):** Iterate an actual `next` variable and stop at `next == Integer.MAX_VALUE` before incrementing. The current saved code instead uses a `long` calculation with the moving count.

### Previous verification

On December 27, an isolated OpenJDK 21 copy of the saved solution passed **12 explicit arrays, one null case, and 10,000 seeded randomized arrays**, compared with a `TreeSet` reference with overflow-safe arithmetic. The repository's entire test suite was **not** run.

## 5. Comparing the 2017 Java archive (view only after coding attempts)

- [`LongestConsecutiveSequence_LC128_Linear_1.java`](LongestConsecutiveSequence_LC128_Linear_1.java): queue + visited set; grows from unseen values in both directions, unlike the 2026 start-only counting approach. No explicit signed-int boundary protection in the archived code.
- [`LongestConsecutiveSequence_LC128_EvenBetter_SpaceOptimized_2.java`](LongestConsecutiveSequence_LC128_EvenBetter_SpaceOptimized_2.java): removes numbers from a set while exploring both directions; also mutates the input during its process. The current 2026 Java leaves input values intact.
- [`HashtableApproach_DidNotRevise_3.java`](HashtableApproach_DidNotRevise_3.java): boundary-merging HashMap sequence lengths. This 2017 code exists but is **not** independently recalled/implemented in 2026.

Old archive coverage is different from current independent mastery.

## 6. Dedicated Markdown-study revision - December 29

**Mode B: Active verbal recall, notes-only. Not coding revision #4.** The problem was restated with examples before discussion.

- **Independently recalled:** Put everything in a `HashSet`; loop the **set**, not the array, to avoid duplicated start work; if `num - 1` exists skip that value; otherwise count successive values while tracking the largest run.
- **Terminology correction:** I initially called a value with no predecessor the *end*; the reviewer corrected it to the **beginning** of a sequence.
- **Integer boundaries:** When asked to examine a fresh example containing signed-int extremes, I correctly recalled **check MIN before subtracting one** and **check MAX before adding one**. This was recalled after an explicit boundary question, not spontaneously before one.
- **Assessment:** Meaningful improvement over December 24/27, when both performance and overflow details needed hands-on fixes. Still **no new Java first-submission evidence** and no independent-mastery upgrade from this notes review.
- **Time:** Not measured. **Latest notes-study date:** December 29, 2026.

## 7. Next spaced Java recall

**Mode A, next coding revision (#4):** At least 24 full hours since the December 27 coding attempt; preferably **December 30-31**, after a delay from today's notes exposure. Use **unfamiliar input examples**, give only the statement and Java signature, and **do not show this note or the previous Java** before I attempt it.

Track: actual start/end time; hint requests; first-submission correctness; duplicate handling; null/empty behavior; both MIN/MAX overflow conditions; and whether the O(n) claim is justified. **No cold independent Java mastery demonstrated yet.**
