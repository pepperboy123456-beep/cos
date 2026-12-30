# LC42 - Trapping Rain Water | 2026 learning and revision notes

**Learning cycle:** December 29-30, 2026. The December 30 O(1)-space implementation continued the previous day's work; **it is not spaced coding revision #2**.  
**Duration:** Not recorded. **Dedicated Markdown-study review:** Not yet recorded.  
**Current 2026 Java:** [\`Solution_2026.java\`](Solution_2026.java) - O(n) time / O(1) auxiliary space, pushed December 30 ([commit 5c40665](https://github.com/pepperboy123456-beep/cos/commit/5c40665a596a2c18e818708dd564af6ebf77b0c4)).  
**Earlier 2026 Java:** [\`Solution_ON_time_ON_space_2026.java\`](Solution_ON_time_ON_space_2026.java) - independently reasoned O(n)-time / O(n)-space approach, pushed December 29.  
**Mastery:** Both approaches implemented in this initial learning cycle, **with specific guided corrections**. Neither has yet been reproduced on a delayed, independent Java revision. Archive coverage is not the same as independent mastery.

## 1. Problem statement, clarified geometry, and example

Given adjacent nonnegative-height bars, each of width 1, sum the **water above lower bars** retained by taller barriers on **both sides**. The bars **touch**, with no physical horizontal gaps. An early diagram incorrectly showed decorative gaps and was corrected. This is **not LC11 Container With Most Water**: LC11 maximizes area between selected boundaries; LC42 sums trapped water over every position.

\`\`\`text
height: [6, 2, 5, 0, 4]
water:  [0, 3, 0, 4, 0] => total 7

At height 2: boundary 6 on left, 5 on right => 5 - 2 = 3.
At height 0: boundary 6 on left, 4 on right => 4 - 0 = 4.
\`\`\`

**Initial clarification I requested (December 29):** I wondered whether the question meant spaces *between* adjacent bars, or just the difference between neighboring heights (\`a[i] - a[i-1]\`). The reviewer clarified the histogram geometry and why retaining barriers on both sides matter. I then began deriving the algorithm.

## 2. December 29 - independently derived O(n)-space approach

I proposed storing, for **each index**, the maximum height strictly to its left and strictly to its right, then subtracting the current bar from the smaller maximum, clamping negative results to zero.

\`\`\`text
maxLeft[i]  = max height at indices 0 ... i-1 (excluding i)
maxRight[i] = max height at indices i+1 ... n-1 (excluding i)

water[i] = max(0, min(maxLeft[i], maxRight[i]) - height[i])
answer   = sum(water[i])
\`\`\`

I independently combined the left-to-right and right-to-left maxima-array computations into **one loop**. The reviewer had asked whether the maxima could be precomputed instead of rescanning every time, but **did not give me the array transitions**.

**Why the saved combined loop has \`i <= n\`:** The left update is conditional on \`i < n\`, while the right update starts at \`i > 1\` and fills \`maxRight[0]\` at \`i == n\`. Shortening the loop to \`i < n\` without restructuring it would skip that final right-array entry. For nonnegative inputs, Java's default array zeros are appropriate for sides with no bars.

### Actual first-code bug: \`Integer.MIN_VALUE\` at empty boundaries

My original draft explicitly filled **both** maxima arrays with \`Integer.MIN_VALUE\`, including the boundaries that have no retaining bar on one side.

\`\`\`diff
- Arrays.fill(maxLeft, Integer.MIN_VALUE);
- Arrays.fill(maxRight, Integer.MIN_VALUE);
\`\`\`

That can make the subtraction overflow to a positive \`int\`, falsely contributing water at an edge. For example, \`[2,0,2]\` should trap 2 units, but the erroneous initialization could add overflowed water at index 0. The reviewer identified this and provided the minimal removal; I applied it and removed the unused import. **The precomputation reasoning was mine; the initialization correction was guided.**

In the December 29 conversation, an isolated OpenJDK 21 version of this corrected method was reported to pass 10 directed examples and 10,000 randomized comparisons with a quadratic reference. That was **not** a full repository test run. The corrected implementation is preserved in [\`Solution_ON_time_ON_space_2026.java\`](Solution_ON_time_ON_space_2026.java).

## 3. December 30 - building the O(1)-space version (guided continuation)

This was **not** a cold or spaced reimplementation: we explicitly resumed yesterday's optimization discussion, revisited the two running maxima and choice of side, and discussed the bar diagram. Earlier learning and archived-code exposure had already occurred. The final Java is **my own code**, but the optimized implementation needed several targeted prompts.

### What I implemented and the sequence of corrections

1. **First draft:** I set \`left = 1\`, \`right = n - 2\`, \`maxLeft = a[0]\`, \`maxRight = a[n-1]\`. These avoid trying to hold water at the two outer boundary bars. I had a branch comparing the two maxima, but calculated \`a[i]\` with no declared \`i\`, never updated either maximum, and used \`while (left < right)\`.
2. **Reviewer feedback:** It pointed out the undefined \`i\`, the stale running maxima, and the skipped middle bar (e.g., \`[5,0,5]\` should trap 5). I changed to \`left <= right\`. Asked which index to process for \`[7,3,0,1,4,0,2,5]\` with \`maxLeft = 7\` and \`maxRight = 5\`, I **correctly answered \`right\`**. The reviewer then directed me to put the water calculation in the appropriate branch.
3. **Next Java draft:** I wrote both branches and updated the maxima, but **advanced the pointer first** and then read \`a[left]\` or \`a[right]\`. This skips over the current bar when updating the corresponding maximum.
4. **Reviewer counterexample and fix:** On \`[30,13,43,2]\`, that draft returns **0** instead of **17**, because it fails to absorb the height-43 bar into \`maxRight\` before moving past it. The reviewer explicitly showed a minimal correction to update the running maximum using the current bar *before* advancing the pointer. This fix was **guided**, not discovered unaided.
5. **My further clarification:** Using the diagram for \`[7,3,0,1,4,0,2,5]\`, I asked whether the maxima should **exclude the current position**. Yes: the boundary strictly beyond index 1 is 7 on the left and 5 on the right; likewise for index 6. I chose an *exclusive-max* ordering aligned with my original O(n)-space formula. The reviewer confirmed this ordering, which I then used in my final code.
6. **Final submission and push:** I put each branch's operations in the order **calculate water at current index -> incorporate current bar into that side's max -> move pointer**. The final pushed Java also adds a \`null\`/empty-array return. The file was verified on GitHub on December 30. No further algorithm changes were needed.

**Only the essential ordering difference (not full Java):**

\`\`\`diff
  result += Math.max(0, maxRight - a[right]);
- right--;
  maxRight = Math.max(maxRight, a[right]);
+ right--;
\`\`\`

Mirror this on the left. Updating the max **before calculating** is also mathematically valid for nonnegative heights: including the current bar can only make its own water contribution zero, never artificially positive. My final version deliberately keeps the current bar **excluded while computing its water**, then includes it for the next index.

### Why the smaller running maximum determines the side

At a step with \`maxLeft > maxRight\`, there is already a left boundary taller than the known right boundary. Thus, for the current **right-side** position, the right maximum is the limiting wall; any as-yet-unseen taller left wall cannot raise that smaller right-side limit. Reverse the argument when \`maxLeft < maxRight\`. Equality may be handled on either side.

\`\`\`text
a = [7, 3, 0, 1, 4, 0, 2, 5]
     0  1  2  3  4  5  6  7    <- indices

Start: left=1, right=6, maxLeft=7, maxRight=5
7 > 5, so process right side.

idx processed (from right)  bar  water added  accumulated
6                            2       3             3
5                            0       5             8
4                            4       1             9
3                            1       4            13
2                            0       5            18
1                            3       2            20

Total trapped water = 20.
\`\`\`

**Complexity:** Each pointer moves inward once per processed position: **O(n) time**, **O(1) auxiliary space**. The current file handles null and empty arrays; the original O(n)-space code is kept separately rather than overwritten.

**Cases discussed (not all claimed to be actual executions of the final pushed Java):** \`[4,1,2,0,3] -> 6\`; \`[7,3,0,1,4,0,2,5] -> 20\`; \`[30,13,43,2] -> 17\`; \`[5,0,5] -> 5\`. On December 30 the pointer logic was also independently checked with an exhaustive Python translation on 349,525 nonnegative arrays of length 0-9 with values 0-3, against a separate reference. This is evidence for the algorithm, **not** a claim that the Java file was compiled or that all these tests ran in the repository.

## 4. Comparison with preserved 2017 code

The 2017 files were read **only after** the first December 29 fresh O(n)-space attempt. They were not hidden throughout the December 30 optimization continuation.

- [\`TrappingRainWater_LC42.java\`](TrappingRainWater_LC42.java): O(n) time and O(n) auxiliary space with **inclusive** maximum arrays (include the current bar), using separate helper methods. Unlike the exclusive version, no clamp is necessary.
- [\`Practice2.java\`](Practice2.java): O(n) time and O(n) auxiliary space, **exclusive** maxima, interior-only summation and clamp. This is especially close to the independently proposed December 29 algorithm.
- [\`TrappingRainWater_LC42_SpaceOptimized.java\`](TrappingRainWater_LC42_SpaceOptimized.java): O(n) time, O(1) space, rolling maxima and pointers. Like the December 30 implementation, it processes the side with the smaller maximum, but it updates each side's maximum **before** calculating water, initializes extrema to \`Integer.MIN_VALUE\`, and starts pointers at the actual ends. The December 30 file starts at interior indices with the two boundary values and uses the **calculate -> update -> advance** convention.

Similarity with preserved 2017 code does **not** establish unaided 2026 recall. The first O(n)-space formulation was independently reasoned out in December 2026, but the December 30 optimized solution came through prior exposure, prompting, and explicit bug fixes.

## 5. Spaced review - track both modes independently

**Mode A - coding revision #2: still pending.** December 29 and December 30 were consecutive parts of one learning cycle, not two delayed independent solves. The next Java recall must be **at least 24 full hours after the December 30 coding attempt**, preferably **December 31 later in the day or January 1+** to ensure spacing. Present only the problem statement, *unfamiliar* examples, constraints and Java signature. Do **not** show this log, the pointer rule, or old Java first. Measure duration, hint requests, first-submission correctness, and whether the correct O(n)-time/O(1)-space solution comes without guidance. Test empty/single/two-element inputs, the sole middle index, a taller bar newly encountered at the moving pointer, and both update-order branches. If any help is needed, do not mark end-to-end independent mastery.

**Mode B - dedicated Markdown study: not yet completed.** Study the geometry, exclusive-vs-inclusive maxima, initialization-overflow bug, smaller-boundary reasoning, skipped-middle bug, and the actual **update-before-moving** correction. Record a real study date and remaining gaps, separately from coding attempts. A recent notes review before coding means the next implementation should be labeled *delayed recall after notes exposure*, not fully cold recall.

**Current assessment (December 30):** LC42 archive covered; both O(n)-space and O(1)-space 2026 versions exist; the latter is pushed. First learning cycle **completed with guidance**. Spaced independent mastery remains **unverified**.
