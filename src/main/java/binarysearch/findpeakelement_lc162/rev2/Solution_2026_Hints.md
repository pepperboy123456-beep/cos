# LC162 - Find Peak Element | December 31, 2026 learning log

**Initial 2026 attempt:** December 31, 2026, conceptual discussion followed by a voice-style guided walkthrough.  
**Duration:** Not recorded.  
**Current Java:** [`Solution_2026.java`](Solution_2026.java) - saved by the assistant after the user requested that the discussed solution be checked in; **the optimized Java was supplied by the assistant, not independently written by the user**.  
**Status:** Problem covered conceptually; **not independently mastered**. A future first independent Java implementation and a delayed coding revision remain necessary.  
**Notes-only review:** Not yet recorded. Creating these notes does **not** count as a Markdown-study revision.

## 1. Problem statement and examples

Given a nonempty integer array with **unequal neighboring values**, return the **index of any one** element strictly greater than its immediate neighbors. Values just outside the original array (indices -1 and n) are treated as negative infinity. Multiple peaks may exist; only **one** index is required.

```text
[2, 5, 9, 6, 3, 7, 4] -> 2 or 5
[4, 8, 12]             -> 2
[8]                    -> 0
[9, 6, 3, 1]           -> 0
```

Keep expected complexity hidden when presenting this as a cold problem or revision: naming it before the attempt gives away the intended optimization.

## 2. What I reasoned independently before guidance

- I independently proposed a **linear scan**, checking each value against its immediate left and right neighbors, with boundary checks.
- I rejected sorting because the problem asks for an **original index** and sorting would not improve over a linear scan.
- I openly said I did **not know** how to eliminate part of an unsorted array; my concern was that the elements could rise and fall unpredictably.
- During the guided discussion I identified **two special features** of this problem: outside-array neighbors are negative infinity, and **any** peak is acceptable instead of a specific peak or all peak indices. I correctly observed that these make the problem different from many ordinary search questions.

**Honest attribution:** I did not independently produce the logarithmic search algorithm. Its comparison rule, boundary update, code and worked example were explicitly supplied by the reviewer. That distinction matters when evaluating delayed recall.

## 3. Sequence of actual guidance and questions

1. **First hint supplied:** Examine the middle element and its neighbor. The initial example was `[2,5,9,6,3,7,4]`, with `mid = 3`, value 6, and the neighboring value 9 on the left. I said the guarantee did not make sense yet.
2. **Reviewer explanation:** If the left neighbor is higher, following increasing values to the left will eventually reach either a local maximum or index 0, whose missing left neighbor is negative infinity. This proves a peak exists somewhere to the left; it **does not mean the middle is a peak**. I asked why this must work if values rise and fall. The reviewer clarified that the **first point where a climb stops** gives a peak.
3. **I requested the full algorithm and cases.** The reviewer gave the `nums[mid]` versus `nums[mid+1]` rule, complete Java, the `high = mid` versus `low = mid+1` boundaries, and an example. This was **direct solution disclosure at my request**.
4. **Repeated spoken walkthrough:** I still had difficulty distinguishing whether the middle itself was a peak from whether **some peak must exist in the retained half**. In voice-style discussion I manually followed progressively higher values to the left: 6, then 9, then possibly 50, 200, etc. I independently completed the explanation that if the climb never stops, index 0 must be a peak because the neighbor outside the array is negative infinity.
5. **The reviewer confirmed:** This leftward walk is a **proof of existence**, not what the optimized code literally does. The optimized code repeatedly halves the range. I requested the code and a step-by-step visual again.
6. **Final code:** The assistant presented the complete optimized Java solution. I said I thought I understood and requested that the assistant check it in. No fresh independent Java implementation was submitted during this session.

**Progress:** I verbally arrived at the crucial boundary-based existence argument *after* substantial guidance. I have not yet demonstrated that I can derive and implement the binary-search boundary rules unprompted.

## 4. The half-elimination guarantee

The central property is **not that the retained half is sorted**. Rather, when a local slope is known, **at least one peak** must exist in a particular half.

```text
Index:  0   1   2   3   4   5   6
Value:  2   5   9   6   3   7   4
                    ^   ^
                   mid mid+1

nums[mid] = 6 > nums[mid+1] = 3

Keep [low .. mid]. There must be a peak at mid or to its left.
The right half may ALSO have a valid peak (7 at index 5).
That does not matter; the problem allows ANY one peak.
```

When `nums[mid] < nums[mid+1]`, there is an uphill step to the right. Either the climb eventually ends at a peak, or reaches the right boundary, which is itself a peak because the outside neighbor is negative infinity. The right side **must contain** an answer, so `low = mid + 1` is safe.

When `nums[mid] > nums[mid+1]`, there is a downhill step to the right. If the left neighbor of `mid` is smaller, `mid` itself is a peak; otherwise, follow the higher neighbor left until a local high point or the left boundary is reached. Therefore a peak exists somewhere in `[low..mid]`, and **`mid` must be retained**: `high = mid`, not `mid-1`.

These arguments depend on two exact task constraints: adjacent values are unequal, and the elements outside the **original** array (not every temporary search subrange) are negative infinity.

### Guided example: one iteration at a time

```text
Input: [2, 5, 9, 6, 3, 7, 4]

low=0, high=6, mid=3   -> 6 > 3 -> high = 3
low=0, high=3, mid=1   -> 5 < 9 -> low = 2
low=2, high=3, mid=2   -> 9 > 6 -> high = 2
low=2, high=2          -> return 2, value 9

Index 5, value 7, is also a valid peak, but was discarded.
```

We compare the middle and its **right** neighbor only. We do **not** first need to test both neighbors to decide which half to keep. Using `while (low < high)` ensures `mid + 1` is in bounds. Once `low == high`, the remaining index is guaranteed to be a peak.

## 5. Complexity, details and verification

**Target algorithm (after solution disclosure):** O(log n) time (roughly halves the candidate range each iteration), O(1) additional space.

**Important:** The code in [`Solution_2026.java`](Solution_2026.java) was copied from the assistant's explicitly disclosed solution at the user's request. A push or a build does **not** turn it into an independent attempt. No new build or test execution is documented here.

**Proposed regression cases, not claimed actually run:**

```text
[8]                  -> 0
[3, 8]               -> 1
[8, 3]               -> 0
[2, 7, 4]            -> 1
[2, 7, 3, 8, 4]      -> 1 or 3
[1, 3, 6, 9]         -> 3
[9, 6, 3, 1]         -> 0
[2, 5, 9, 6, 3, 7, 4] -> 2 or 5
```

## 6. Comparison with preserved 2017 archive (reviewed after the 2026 discussion)

- [`Linear.java`](Linear.java) explicitly compares each element with its two neighbors, treating absent neighbors as `Integer.MIN_VALUE`. This corresponds to my first 2026 conceptual approach; note that `Integer.MIN_VALUE` is an imperfect stand-in for mathematical negative infinity if an actual array value equals `Integer.MIN_VALUE`.
- [`OptimizedLinear.java`](OptimizedLinear.java) and [`Practice.java`](Practice.java) scan adjacent pairs for the **first descent** and otherwise return the last index, which works under the unequal-adjacent-values guarantee. They still scan linearly.
- [`Logarithmic_NotSureThisWorksForArray554.java`](Logarithmic_NotSureThisWorksForArray554.java) is an earlier recursive half-search **with a problematic boundary rule**: on a descent it recurses on `[low,mid-1]` and can discard `mid` even when it is the peak. Its own filename records uncertainty. The newly saved assistant-supplied 2026 solution instead keeps `mid` with `high = mid`.

No earlier archival solution was used as a prompt before the 2026 initial reasoning.

## 7. Revision targets and next session

**Mode A - delayed independent Java recall: pending.** First possible date is at least 24 hours after the December 31 exposure; suggested **January 2-3, 2027**, ideally with enough distance from today's fully disclosed code. Present only the problem statement, fresh examples, neutral constraints and Java signature. **Do not** reveal algorithm category, complexity requirement, old notes, code or hints beforehand.

**What to measure:** Start and finish time; whether the user independently chooses a half-elimination method; why the retained half is guaranteed to contain a peak; whether `mid` is retained on a descending slope; why `mid+1` is in bounds; actual hints and edge-case errors. If the algorithm or bounds are supplied again, **do not** mark independent mastery.

**Mode B - Markdown-only study: pending.** Revisit the existence proof with a different array that contains multiple peaks and one with a very high value outside the retained region; verify that the current-boundary logic and actual-array negative-infinity convention make sense. Record the date only when deliberate study happens.

**Assessment:** The 2026 conceptual review was completed with guidance; code was supplied and checked in by the assistant. Archive coverage is improved, but cold independent mastery remains to be earned.
