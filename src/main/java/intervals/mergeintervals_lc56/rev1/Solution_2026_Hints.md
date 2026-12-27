# LC 56 - Merge Intervals: 2026 Study Notes

**First 2026 attempt:** Began December 25, 2026; final corrected implementation submitted in chat December 27, 2026.  
**New Java class:** `Solution_2026.java` (provided in chat; **not yet pushed to GitHub** as of this notes commit).  
**2017 versions:** [Practice.java](Practice.java), [UsingSorting.java](UsingSorting.java), [TLE_NoSorting_UsingTempLinkedList.java](TLE_NoSorting_UsingTempLinkedList.java).  
**Learning outcome:** Algorithm understood and correct Java implementation produced **with guidance**. **Not an independently mastered first solve.**  
**Elapsed solution time:** Not recorded. Work was spread across multiple sessions, so do not infer a time from the chat timestamps.  
**Next revision:** No earlier than **24 full hours after the December 27 attempt**, target December 28 or later. Do not open this file or either year's code before the fresh attempt.

## 1. Problem and examples

Given unsorted closed intervals `[start, end]`, merge overlapping intervals. Touching endpoints **do** overlap. Constraints for LC 56 include at least one interval, so initialization from `intervals[0]` is valid.

```text
[[1,3], [2,6], [8,10], [15,19], [7,18]]
  -> [[1,6], [7,19]]

[[1,4], [4,5]]
  -> [[1,5]]

[[1,10], [2,3], [4,5]]
  -> [[1,10]]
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

```java
public int[][] merge(int[][] intervals) {
    ArrayList<int[]> tempOutput = new ArrayList<>();

    Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

    int start = intervals[0][0];
    int end = intervals[0][1];

    for (int i = 1; i < intervals.length; i++) {
        if (intervals[i][0] <= end) {
            end = Math.max(intervals[i][1], end);
        } else {
            int[] out = new int[2];
            out[0] = start;
            out[1] = end;
            tempOutput.add(out);

            start = intervals[i][0];
            end = intervals[i][1];
        }
    }

    int[] out = new int[2];
    out[0] = start;
    out[1] = end;
    tempOutput.add(out);

    int[][] output = tempOutput.toArray(new int[tempOutput.size()][]);
    return output;
}
```

**Assessment:** Correct on LC 56's specified nonempty input; the algorithm does not require further changes. The final code was submitted in chat and compiled there by the assistant; the user normally pushes their own Java files.

Optional cleanup only: remove unused `Collections`, `Comparator`, and `List` imports. The current method sorts its input array **in place**, which is permitted here but worth noting.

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

## 8. Next spaced revision - prove independent mastery

**First revision:** Target **December 28 or later**, and in all cases **at least 24 full hours after the actual December 27 attempt**.

- Without reading any code or notes, state how to solve the problem and implement using `int[][]` in Java.
- Independently decide how to sort, what interval state to maintain, and when to output a finished interval. In particular, remember the **final interval** without prompting.
- Test nesting, touching endpoints, adjacent but non-overlapping intervals, and a single interval.
- Record actual duration, hints requested, whether bugs were fixed after review, and time/space complexities.
- Count independent mastery only if the approach and correct code are reconstructed unaided after the delay.

**Current status:** Archive LC 56 covered; initial solution correct after coaching, but spaced independent mastery remains unverified.
