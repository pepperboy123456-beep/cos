# LC42 - Trapping Rain Water | 2026 learning notes

**First fresh attempt:** December 29, 2026. **Status:** Correct O(n) Java after **one guided implementation fix**; core algorithm and linear-time precomputation **derived independently**. Not yet independently mastered on a delayed Java revision.  
**Duration:** Not recorded.  
**2026 Java:** `Solution_2026.java` shared in chat on December 29; **not yet pushed to the repository when this note was created**. The user normally pushes their own Java files; don't claim that code is committed until verified.  
**Archive:** [`TrappingRainWater_LC42.java`](TrappingRainWater_LC42.java) | [`Practice2.java`](Practice2.java) | [`TrappingRainWater_LC42_SpaceOptimized.java`](TrappingRainWater_LC42_SpaceOptimized.java).  
**Current algorithm:** O(n) time, O(n) auxiliary space for two arrays.

## 1. Problem clarification and a fresh example

Given adjacent nonnegative-height bars, each width 1, sum the **water above lower bars**, retained by taller barriers on **both sides**. There are **no physical gaps between adjacent columns**. The initial visual example accidentally showed decorative white gaps, which confused the meaning; a corrected diagram removed them. This is **not LC11 Container With Most Water**: LC11 maximizes an area between two chosen lines; LC42 totals water across all indices.

```text
height: [6, 2, 5, 0, 4]
water:  [0, 3, 0, 4, 0]  => total 7

At height 2: tall boundary 6 on left, 5 on right => water 5-2 = 3.
At height 0: tall boundary 6 on left, 4 on right => water 4-0 = 4.
```

**Clarification I asked for:** I initially wondered whether water meant the physical spaces *between adjacent bars* or a difference of neighboring heights (`a[i] - a[i-1]`). The reviewer explained that adjoining histogram bars have no horizontal gaps and that both left and right containing barriers are required. Only then did I start deriving the algorithm.

## 2. What I independently derived before algorithm hints

I proposed storing, for **each index**, the largest height seen to its left and to its right, then adding the **smaller of those two maxima minus the current height**. I explicitly pointed out that if the current bar is taller than either limit, no water should count.

Mathematical invariant:

```text
maxLeft[i]  = maximum height at indices 0 ... i-1
maxRight[i] = maximum height at indices i+1 ... n-1

waterAtI = max(0, min(maxLeft[i], maxRight[i]) - height[i])
answer   = sum(waterAtI) over all i
```

This 2026 version uses **strictly outside** maxima. Other valid solutions include the current bar in each maximum; both conventions yield the same final trapped-water sum if used consistently.

I built both arrays in **a single loop**, moving from opposite ends simultaneously. That choice was mine. The reviewer had asked whether these maxima could be computed without scanning the whole input afresh for each index, but **did not supply the loop or the array-transition algorithm**.

### Why the current combined loop runs to `i <= n`

The left-array update runs only for `i < n`; the right-array update begins at `i > 1` and finally fills `maxRight[0]` **when `i == n`**. Therefore `i <= n` is intentional in this exact implementation; changing it to `i < n` alone would leave that entry uncomputed. The leftmost entry has no bar to its left; the rightmost entry has no bar to its right.

For nonnegative heights, both arrays can safely start with Java's default **zero** values for the empty-side boundary.

## 3. The one real correctness bug in my first Java submission

I initially initialized **both** maximum arrays to `Integer.MIN_VALUE`, even though the first left maximum and last right maximum have **no containing bars on their respective sides**.

```java
Arrays.fill(maxLeft, Integer.MIN_VALUE);
Arrays.fill(maxRight, Integer.MIN_VALUE);
```

This produces an incorrect contribution at an edge because subtracting a nonnegative `height[i]` from `Integer.MIN_VALUE` may overflow into a huge positive `int`. For instance, `[2,0,2]` should trap 2 units, but the initial code would include overflow at index 0.

**Reviewer's correction, requested as a minimal fix:** Remove both `Arrays.fill` lines. Java zero-initialized arrays are correct for the nonnegative-height constraints. I made this correction and removed the unused `Arrays` import. **The algorithm itself was already correct** before that correction.

```diff
- Arrays.fill(maxLeft, Integer.MIN_VALUE);
- Arrays.fill(maxRight, Integer.MIN_VALUE);
```

**Current 2026 submission:** Corrected code was posted in chat with no fill calls. Reviewer validated the exact method independently with OpenJDK 21: it printed **6** for the submitted `[4,1,2,0,3]` example, and passed **10 directed cases plus 10,000 seeded random arrays** against an independent quadratic reference. This verifies the submitted method in isolation, **not** a full repository test run or a GitHub push.

No further Java algorithm modifications are needed. `null` is not guarded in the submitted 2026 version, but null inputs are not part of LC42's standard constraints. Empty array returns 0.

## 4. Comparison with the preserved 2017 archive

Opened **only after** the fresh 2026 implementation:

- [`TrappingRainWater_LC42.java`](TrappingRainWater_LC42.java): Same O(n)-time, O(n)-space **two-array maximum** method. The 2017 version uses **inclusive** left/right maxima (each includes the current bar), computed by separate helper methods. It doesn't require a `max(0, ...)` clamp because the inclusive maxima are at least the current height. The 2026 version uses **exclusive** maxima and a clamp, computing both arrays in one loop.
- [`Practice2.java`](Practice2.java): Same **exclusive** maxima convention as the 2026 implementation; calculates water only for interior indices and uses a `max(0, ...)` clamp. This is especially close to my new derivation.
- [`TrappingRainWater_LC42_SpaceOptimized.java`](TrappingRainWater_LC42_SpaceOptimized.java): Older **O(n) time, O(1) auxiliary space** two-pointer solution. It tracks rolling left/right maxima, and processes the side whose maximum is smaller, since that smaller limit is enough to determine the water on that side. **I did not derive or implement this optimized form independently today.**

Reproducing a familiar algorithm from 2017 still counts as **2026 independent conceptual recall** only where it was reconstructed before seeing the archived code. This attempt's core O(n) method **was** derived without algorithmic hints, though the first code needed a boundary-initialization fix.

## 5. Next review - keep two modes separate

**Mode B (dedicated Markdown study):** Revisit the meaning of *water above bars*, why left/right maxima are needed, the inclusive-versus-exclusive convention, and the MIN_VALUE overflow mistake. Record an actual notes-review date only when the review happens - creating this file is not a review.

**Mode A (spaced Java revision #2):** No earlier than **24 full hours after the December 29 coding attempt**, ideally December 31 or later. Give a **fresh input** and only the problem/signature; don't show this note, the formula, or the 2017 solutions first. Track elapsed coding time (or 'not recorded'), whether both maxima and the formula were recalled unprompted, whether boundary initialization and empty inputs were correct on the first submission, and any hints needed. A stretch goal is to reconstruct **O(1) space** without assistance after the original O(n)-space version is independently secure.

**Independent mastery:** Not yet established by delayed coding. **Archive coverage:** LC42 reviewed and compared with 2017 sources.
