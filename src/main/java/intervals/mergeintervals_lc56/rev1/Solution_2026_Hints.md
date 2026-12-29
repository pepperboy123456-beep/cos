# LC 56 - Merge Intervals: 2026 Study Notes

**First 2026 attempt:** Began December 25, 2026; final corrected implementation submitted in chat December 27, 2026.  
**Current Java:** [`Solution_2026.java`](Solution_2026.java) (December 27 implementation, now verified on GitHub `main`; the user pushes their own Java).  
**2017 versions:** [Practice.java](Practice.java), [UsingSorting.java](UsingSorting.java), [TLE_NoSorting_UsingTempLinkedList.java](TLE_NoSorting_UsingTempLinkedList.java).  
**Learning outcome:** First complete Java solution (December 27) was guided. On December 29, a **notes-only conceptual revision** independently recalled sorting and the running merged interval, but the inclusive touching-endpoint boundary needed a prompt. No new Java implementation; independent mastery remains unverified.  
**Elapsed solution time:** Not recorded. Work was spread across multiple sessions, so do not infer a time from the chat timestamps.  
**Latest revision:** **December 29, 2026 - Markdown/conceptual review only (Mode B), completed**. **Latest Java implementation:** December 27, 2026. **Java coding revision #2:** still pending; December 29 does **not** advance its count. No new implementation was attempted.

## 1. Problem and examples

Given unsorted closed intervals `[start, end]`, merge overlapping intervals. Touching endpoints **do** overlap. Constraints for LC 56 include at least one interval, so initialization from `intervals[0]` is valid.

```text
[[14,17], [3,7], [6,11], [22,25], [17,19]]
  -> [[3,11], [14,19], [22,25]]

[[6,9], [9,13]]
  -> [[6,13]]

[[2,16], [5,8], [10,12]]
  -> [[2,16]]
```

## 2. Initial independently proposed idea - coordinate coverage array

Before any algorithm hints I proposed:

1. Find the largest endpoint (and initially considered the smallest for a compact range).
2. Allocate an integer array indexed by coordinate.
3. Mark every position covered by any interval with `1`.
4. Scan consecutive marked positions and report their first and last coordinates.

I independently described this representation, which uses bounded coordinates instead of ordering the intervals.

The first code placed `1` in `coverage[j]` for every integer `j` between each interval's endpoints, inclusive. The method was an interesting alternative, but **not generally correct as written**.

### Fundamental representation error: adjacency is not overlap

```text
Input A: [1,3], [4,6]  -> [[1,3], [4,6]]
Input B: [1,3], [3,6]  -> [[1,6]]

Both inputs yield:
Coordinate:  1  2  3  4  5  6
Coverage:    1  1  1  1  1  1
```

These different inputs become identical once reduced to a single coverage bit. No final scan of those bits can reconstruct whether the original intervals overlap. This counterexample was **shown by the assistant** after my initial code, not something I independently identified.

### Implementation issues in the coverage approach

Actual issues in my early drafts:

- Compared the loop index `i` against `1`, rather than checking `coverage[i]`.
- Inner scan loops initially had no bounds checks; later corrected to check `i < coverage.length` before accessing `coverage[i]`.
- Allocated `int[intervals.length][intervals.length]` instead of a two-column output array.
- Returned the full preallocated array, including unpopulated `[0,0]` rows, rather than trimming to the result count.
- The representation still merged adjacent non-overlapping intervals even after Java boundary fixes.

These are **actual mistakes**. Do not present them as final-code issues.

### My attempted improvement: keep interval identities

I independently proposed storing the **input interval index** at each covered coordinate. When two intervals shared a coordinate, I suggested keeping the smaller index. The assistant showed that this still erased overlap information.

On being prompted, I explored keeping **all covering interval indices**, e.g.:

```text
0: [1,4]
1: [3,6]
2: [6,8]
3: [10,12]

Coordinate 1-2 -> {0}
           3-4 -> {0,1}
             5 -> {1}
             6 -> {1,2}
           7-8 -> {2}
          10-12 -> {3}
```

I recognized that overlaps are **transitive**: 0 connects to 1 and 1 to 2, hence 0,1,2 form one merged interval `[1,8]`. I proposed an `ArrayList<HashSet<Integer>>` of clusters and combining clusters that share interval indices. The assistant mentioned **Disjoint Set Union (Union-Find)** as a related graph technique and recommended not overengineering this for LC 56.

This exploration is conceptually valuable but **was not implemented as a finished correct method**. It is not the preferred interview solution.

## 3. Pivot to simpler algorithm - what was independent versus guided

**Assistant prompt:** If the input could be rearranged, in what order would merging be easiest?

**My answer, independently:** **Sort by interval start.** I proposed checking whether the current interval's start is less than the prior interval's end, retaining the earliest start and extending the latest end.

The assistant then explained why I must compare against the **current merged interval's** end, rather than necessarily the immediately previous **input** interval's end.

I correctly answered a follow-up about nested intervals: for `[1,10], [2,3], [4,5]`, the merged end must remain `10`, using the **maximum** of the existing merged end and the next interval's end.

The assistant also supplied Java API guidance for using an `ArrayList<int[]>` for unknown output length and `toArray(new int[result.size()][])`. This was requested implementation help, not independent API recall.

### Critical overlap boundary - reinforced December 29, before coding

For **closed** intervals, a next interval whose start **equals** the current merged end still overlaps at that endpoint. The test is therefore:

```java
if (intervals[i][0] <= end) { // NOT strictly <
    // Merge with the current interval.
}
```

```text
Current merged interval: [6, 13]
Next interval:           [13, 18]
Shared endpoint: 13 -> overlap; merged result is [6, 18]

Current: [6, 13]
Next:    [14, 18]
Gap between 13 and 14 -> do NOT merge
```

**Attribution for December 29 spaced recall:** I independently explained sorting by start, maintaining a running `start`/`end`, comparing the next start with the **merged** end, and extending the end via `max`. But I initially used **strict `<`**, without recalling that touching endpoints count as overlapping. The assistant explicitly supplied `<=` with a touching-interval example **before my Java revision implementation**; I then asked for this exact correction to be recorded. **This is a boundary hint received, not a fully unaided solve.** The correct condition already existed in my older pushed December 27 implementation; remembering it now was not automatic.

### Core method

Sort by the first endpoint. Track the current merged `start` and `end`.

```text
Sorted:   [1,3] [2,6] [7,18] [8,10] [15,19]

Current:  [1,3]
Next:         [2,6]       => overlap, extend end to 6
Next:                 [7,18] => no overlap, output [1,6], start [7,18]
Next:                        [8,10] => contained, keep end 18
Next:                                [15,19] => overlap, extend end 19

After loop: output remaining [7,19]

Final: [[1,6], [7,19]]
```

**Invariant:** At the beginning of each iteration, `[start,end]` is the fully merged block of overlapping intervals seen since the most recent output, and every previously emitted output interval is complete.

## 4. 2026 Java iterations - exact mistakes and corrections

### Draft 1 of the sorting-based implementation

- Initialized `start = intervals[0][0]` but `end = 0`, rather than starting with the first interval's end.
- Compared `intervals[i][0] <= intervals[i - 1][1]`, which fails for nested intervals `[1,10], [2,3], [4,5]` because the previous input end can be smaller than the current merged end.
- Added the **new** interval in the no-overlap branch instead of outputting the completed **old merged** interval first.
- Forgot to add the final merged interval after the loop.
- Had not implemented sorting.

The assistant explicitly pointed out all of these issues and supplied targeted counterexamples.

### Draft 2 - independently edited after review

Corrected initialization, compared the current start to the **merged `end`**, and emitted the old merged block before starting another. Still forgot the final output.

### Draft 3 - conditional final output

I attempted to emit the last interval only when `i == intervals.length - 1` **inside the overlap branch**.

Assistant counterexample:

```text
Sorted input: [1,3], [2,6], [8,10]

i=1: overlap -> merged [1,6]
i=2: no overlap -> emit [1,6], start [8,10]
end of loop: [8,10] was never emitted
```

I initially questioned this behavior because I had not noticed the last-iteration condition was nested inside the overlap branch. After the walkthrough, I moved the final emission **outside the loop**, making it unconditional. This was an important actual learning point.

### Draft 4 - final interval fixed, sort still missing

The loop now correctly managed merges and emitted the final block, but input remained unsorted. Assistant supplied the one-line sort:

```java
Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
```

**This exact sort statement was provided as a hint, not independently coded from memory.** I added it in my next submission.

### Final submitted implementation (December 27)

**Full Java source:** [`Solution_2026.java`](Solution_2026.java). The important merge invariant, missing-final-emission bug, and small fixes are described above; no duplicate method is needed in these notes.

**Assessment of December 27 solution:** Correct on LC 56's specified nonempty input; it was submitted in chat, checked in an isolated Java test harness (see Section 6), and is now **pushed and verified** on `main`. The user normally pushes their own Java files. This is **separate** from the still-in-progress December 29 coding revision.

Optional cleanup only: remove unused `Collections`, `Comparator`, and `List` imports from the **currently pushed** Java file. The method sorts its input array **in place**, which is permitted here but worth noting.

## 5. Complexity - include Java implementation details

Let `n` be the number of intervals.

- Sort by start: **O(n log n)** time.
- Single scan and merge: **O(n)** time.
- Overall: **O(n log n)**.
- Merging state alone: **O(1)** auxiliary space, excluding result.
- Sorting Java `int[][]` with a comparator: up to **O(n)** auxiliary space in worst case, because it sorts references with the stable object-array sort.
- Output: up to **O(n)** intervals (also O(n) for the dynamic output list).

This differs from the first coverage approach, which depended on coordinate range `R`; worst-case marking was O(nR), with O(R) coverage storage.

## 6. Verification - actually run versus merely suggested

**Actually compiled and executed:** The assistant compiled the exact final Java method with `javac` and ran a Java harness with these 8 cases, all passing:

| Case | Input | Expected / actual |
|---|---|---|
| User sample | `[[1,3],[2,6],[8,10],[15,19],[7,18]]` | `[[1,6],[7,19]]` |
| Single interval | `[[5,7]]` | `[[5,7]]` |
| Nested | `[[1,10],[2,3],[4,5]]` | `[[1,10]]` |
| Touching endpoints | `[[1,4],[4,5]]` | `[[1,5]]` |
| Adjacent but separate | `[[1,3],[4,6]]` | `[[1,3],[4,6]]` |
| Unsorted | `[[8,10],[1,3],[15,18],[2,6]]` | `[[1,6],[8,10],[15,18]]` |
| Equal starts | `[[1,2],[1,4],[1,3]]` | `[[1,4]]` |
| Zero-length | `[[0,0],[1,1]]` | `[[0,0],[1,1]]` |

**Not claimed:** LeetCode submission or exhaustive judge coverage.

## 7. 2017 archive comparison - read after finishing 2026 attempt

- [`Practice.java`](Practice.java) sorts by start, maintains `startOfMergedInterval` and `endOfMergedInterval`, merges using the same overlapping condition and `Math.max`, and explicitly emits the final block. It uses a `List<Interval>` class interface and has an empty/null guard. **The core approach matches the final 2026 version.**
- [`UsingSorting.java`](UsingSorting.java) also sorts by start, but treats the **last emitted output element** as the active merged interval, replacing that entry after each overlap instead of holding `start` and `end` separately.
- [`TLE_NoSorting_UsingTempLinkedList.java`](TLE_NoSorting_UsingTempLinkedList.java) tries a more complicated unsorted pairwise merge with repeated scanning of previous output intervals; its name explicitly records time-limit problems. The 2026 detour through coordinate coverage and clustering is different, but likewise demonstrates why avoiding sorting is not automatically a win.

Unlike the 2017 `Practice.java`, the 2026 method follows LeetCode's modern `int[][]` signature, omits a null/empty guard because the constraints guarantee `n >= 1`, and uses a concise comparator.

**Important:** The final 2026 algorithm was partly guided through counterexamples and the exact sort API. Similarity to the preserved 2017 solution does not prove independent recall.

## 8. December 29 Markdown-only revision - completed; Java revision pending

**Mode B - conceptual/Markdown study, December 29 (completed).** I reviewed the problem verbally rather than implementing it. Without opening the previous code, I independently recalled **sort by start**, maintain the current merged **start and running end**, extend the end to the maximum on overlap, and emit the previous block when a gap starts a new one. I initially said **strict `<`**. The reviewer pointed out the required **`<=`** check when endpoints touch and reminded me to add the final merged interval after the loop. I specifically requested that this boundary guidance be recorded. **No Java code was written or submitted during this review.** Duration was not measured.

**Attribution:** Core approach recalled independently in this discussion; touching-endpoint boundary and final-output reminder were **guided**. This is **not a Java coding revision**, even though an implementation was initially planned; the user explicitly chose to defer Java and move on.

**Next Mode A - spaced Java implementation (#2): pending.** The last completed Java attempt was December 27, so the minimum 24-hour spacing is already satisfied. Prefer a later cold attempt (e.g., December 30-31) to create distance from today's explanations. Present the problem and a **fresh example** only, without the old code, this file, or algorithm hints. Record actual duration or 'not recorded', hints, first-submission correctness, the inclusive boundary, sorting, nested intervals, and final interval emission. Do not claim independent mastery until a delayed implementation succeeds without assistance.

**Fresh example policy:** Use unseen interval values in future review prompts. Historical examples earlier in these notes document actual past errors or tests and should not be reused as leading prompts.

**Current status:** Archive LC56 covered; December 29 **notes-only review complete**, **coding revision #2 not attempted**, independently mastered Java solution **not yet demonstrated**.
