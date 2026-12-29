# LC 152 - Maximum Product Subarray | 2026 learning log

**First 2026 coding attempt:** December 28, 2026.  
**Status:** Corrected Java solution, **guided** - not yet independently mastered.  
**Duration:** Not recorded.  
**Java:** [`Solution_2026.java`](Solution_2026.java). Do not duplicate the complete source here.  
**Time / space:** O(n) time, O(n) extra space for the current two arrays. Can be reduced to O(1) extra space because only the previous pair is required.

## What I reasoned out myself

I initially connected this problem to LC560 (contiguous subarray sums). I realized that the product can change drastically when a **negative number** appears, and that a large negative product might become the best positive product after another negative number. I independently proposed tracking **two products and a rolling global maximum**.

My initial framing used “largest positive product” and “largest negative product,” with a proposed reset of the positive product whenever a negative value appears. The reviewer clarified that the useful quantities are the **numerical maximum and minimum of all nonempty contiguous subarrays ending at the current index**, regardless of sign. Either extreme can be positive, negative, or zero.

I correctly saw that zeros break multiplication chains; restarting a subarray at the current element is how the recurrence naturally handles zero and sign changes.

## Guidance received before my first Java draft

The reviewer provided the three candidates that must be compared at each position:

1. The current element alone (start a new subarray).
2. The previous maximum-ending-here product multiplied by the current element.
3. The previous minimum-ending-here product multiplied by the current element.

Take the **maximum** of those candidates for the new maximum, and the **minimum** for the new minimum. Then update the best product seen anywhere.

```text
nums:        -2      3       -4
maxHere:     -2      3        24
minHere:     -2     -6       -12
global best: -2      3        24

At -4: candidates are -4, (3 * -4) = -12, (-6 * -4) = 24.
```

**Attribution:** The two-extremes concept was my own reasoning; the precise three-candidate recurrence was explicitly supplied in a hint before I coded it.

## Errors in my first submitted Java

I allocated two arrays, `maxHere[]` and `minHere[]`, and initialized both at index 0 correctly. But my transitions were:

```java
maxHere[i] = Math.max(maxHere[i-1], maxHere[i-1] * nums[i]);
minHere[i] = Math.min(minHere[i-1], minHere[i-1] * nums[i]);
```

Two distinct correctness problems:

- **Broke contiguity.** Carrying forward `maxHere[i-1]` without multiplying by `nums[i]` means `maxHere[i]` might *not* be the product of a subarray ending at `i`. For `[2,3,-2,4]`, it incorrectly gave 24 instead of 6 by effectively skipping the intervening `-2`.
- **Ignored the opposite extreme.** `maxHere[i]` never considered the prior minimum, so `[-2,3,-4]` gave 8 instead of 24. Similarly, the new minimum must consider the previous maximum when multiplied by a negative element.

The reviewer supplied a corrected full implementation **after I explicitly requested it**, then showed a minimal diff when I requested one. The corrected code evaluates three candidates using values from `i-1` for both arrays. The previous line `result = Math.max(result, nums[i])` became redundant, since starting fresh at `nums[i]` is included in `maxHere[i]`.

**Invariant:** `maxHere[i]` and `minHere[i]` are extremes **among nonempty subarrays ending exactly at `i`**. `result` is the maximum **over all endpoints examined so far**.

## Verified examples

| Input | Expected maximum product |
| --- | ---: |
| `[-2]` | -2 |
| `[2,3,-2,4]` | 6 |
| `[-2,0,-1]` | 0 |
| `[-2,3,-4]` | 24 |
| `[0]` | 0 |

**Verification on Dec 28:** An isolated OpenJDK 21 copy of the corrected method passed **10 directed cases and 10,000 seeded randomized cases** checked against brute-force contiguous-subarray enumeration. This was **not the repository's full build or test suite**.

## Comparison with my preserved 2017 implementations

Only opened after my first 2026 attempt:

- [`Aftab.java`](Aftab.java) computes the same minimum/maximum ending-here recurrence, but keeps only previous/current scalar values, so it uses **O(1)** auxiliary space.
- [`Practice.java`](Practice.java) also keeps scalar extremes, saving old values before updating both. The 2026 arrays are easier to inspect while learning, but use O(n) space and offer no time-complexity advantage.

**Accuracy about independence:** The existence of these 2017 O(1) implementations does not mean I independently reconstructed that optimized storage in 2026. The reviewer mentioned the optimization after supplying the corrected array-based code.

## Next revision activities

**Mode B - deliberate Markdown study:** Review this note separately later; compare the two tracked extremes, the three candidates, and the contiguity invariant. Reading/writing the note is **not** a coding revision.

**Mode A - next Java recall:** No earlier than **24 full hours after the Dec 28 attempt**, suggested **Dec 30-31**. Present the problem alone, without this note or Java code. Measure elapsed time and independence. Target: independently derive both transitions, handle negatives/zeros, and implement O(n) time with O(1) auxiliary space. If guidance is needed, mark the result as guided, not mastered.

## December 29, 2026 - source verification, not a revision

I asked for a check of the previously corrected implementation and reposted its source. The actual pushed [`Solution_2026.java`](Solution_2026.java) on `main` matches that corrected version: it initializes both extrema from the first number, evaluates the current number and both previous extrema multiplied by it, then updates the global maximum. No code changes were necessary.

**Do not count this as a Java coding revision or Markdown-study revision.** I did not rederive or reimplement the algorithm independently today. The next delayed coding attempt remains scheduled **no earlier than 24 hours after the December 28 attempt**, preferably cold, with a goal of O(1) auxiliary space and explicit tracking of hints and speed.
