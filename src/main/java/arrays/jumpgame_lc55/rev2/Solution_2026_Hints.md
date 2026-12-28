# LC 55 - Jump Game | December 27-28, 2026

**Status:** First 2026 learning cycle completed, with guidance. **Not independently mastered.**  
**Coding:** Began reasoning on December 27; recursive and greedy implementations refined on December 28. These corrections in the same learning cycle are **not** spaced coding revisions.  
**Duration:** Not measured. **Separate Markdown-study review:** not yet done.  
**Java:** [Greedy `Solution_2026.java`](Solution_2026.java) | [Memoized recursion `Solution_Recursive_2026.java`](Solution_Recursive_2026.java)  
**Complexities:** Memoized recursion: O(n²) worst-case time, O(n) memo + call stack. Greedy: O(n) time, O(1) auxiliary space.

## 1. My initial idea: explore jumps recursively

I began by treating every reachable jump as a branch, then evolved this into recursion with a memo array:

- `-1`: unknown; `0`: cannot reach the end from this index; `1`: can reach the end.
- I wrote the recursive implementation rather than copying the archived code.
- My original recursion accidentally recursed to `index + 1` for **every** jump distance, instead of `index + i`. This failed on `[2,0,0]`.
- I then mistakenly stored success at `memo[i]`, where `i` was a **jump length**, rather than the actual starting position `memo[index]`. The reviewer flagged this.
- I originally checked `canDo` at the *start of the next* loop iteration. After discussion, I simplified it to return directly when a recursive call succeeded and record `memo[index] = 0` after every possible jump failed.
- I moved the null/empty guard into the public method before allocating the memo array. The recursive method returns true for null/empty input, while the greedy method returns false for an empty input; LeetCode's usual constraints are nonempty arrays.

My analogy: **“If you can get to the bridge, there is always a next bridge. But ... if you can't get to the bridge at all, then you don't get a connection.”**

## 2. Why the greedy idea was initially hard to trust

I worried that jumping to the **farthest** reachable index could land on a `0` dead end, while a shorter jump might allow progress. That was a valid objection to a greedy algorithm that **commits to jumping** to the farthest index.

The guided breakthrough: **the scan does not commit to any jump**. It maintains the farthest index reachable from *any* already-reachable position. Because a jump length is a **maximum**, every shorter jump is also permitted; the reachable region has no gaps.

```text
index:       0   1   2   3   4   5
value:       2   0   3   0   0   1

After index 0: farthest = 2
Index 1: reachable, but 0 extends nothing
Index 2: reachable, extends farthest to 5
Answer: true. We never "landed on" index 1.
```

The two **different questions** at each position are:

1. **Can I even use this index?** If `i > farthest`, it is unreachable, so stop.
2. **Can this reachable index extend the range?** Update with `Math.max(farthest, i + a[i])`.

Do not conflate *the array position being scanned* with *a position selected for an actual jump*.

## 3. Actual mistakes while writing the O(n) Java

I independently wrote the `Math.max(farthest, i + a[i])` reach update after the farthest-reach discussion, but needed repeated guidance for its correct placement and conditions.

- **Used unreachable indices:** Initially no check before inspecting `a[i]`. With `[0,2,3]`, this treated an unreachable jump at index 1 as real.
- **Off-by-one:** Initially tested `farthest >= a.length`; the last index is `a.length - 1`. Example: `[2,0,0]` is reachable.
- **Impossible condition:** I tried testing `farthest < a[i] + i` *after* the `Math.max` assignment. This cannot be true by definition.
- **Tried reconstructing prior reach by arithmetic:** `farthest + a[i] < i + 1` wrongly rejected `[0]`; then `farthest - a[i] < i + 1` wrongly rejected even `[2,3,1,1,4]` at index 0.
- **Final guided correction:** Compare `i` with the **previous** `farthest` *before* updating it. The exact condition was explicitly given by the reviewer. I then applied it and submitted the correct greedy source.

The two-line invariant worth retaining (not a full implementation):

```java
if (i > farthest) return false; // Do this BEFORE updating.
farthest = Math.max(farthest, i + a[i]);
```

My 2026 method also returns `true` as soon as `farthest >= a.length - 1`. That early-exit improvement was present in my final submitted code, and I independently noticed its advantage over the old archived implementation **after comparing them**.

**Important attribution:** The greedy approach and reachability condition emerged through assistant questions, examples, and an explicit final correction. This was a successful **guided recovery**, not a cold independent solve.

## 4. Comparison with the preserved 2017 Java archive

- [`Solution.java`](Solution.java) already uses the same farthest-reach greedy approach; it scans all array indices before returning `true`.
- [`PracticeSolution.java`](PracticeSolution.java), discussed in chat, included an old note: **“Note how this if condition should be before the jump.”** This is exactly the placement bug I repeated in 2026. (File availability may differ between repository revisions.)
- [`BruteForceSolution.java`](BruteForceSolution.java) explored possible jumps recursively, similar to my initial approach.
- [`GraphSolution_TLE.java`](GraphSolution_TLE.java) performs breadth-first search, putting every unvisited jump destination in a queue and using a `HashSet` to avoid duplicate visits. I correctly described that mechanism after seeing the archive. It can take O(n²) work or worse waste from out-of-bounds enqueues because its destinations are not capped to the array.
- **New improvement I explicitly identified:** Unlike the 2017 greedy file, my 2026 greedy method can return success immediately once the last index is in reach. Same O(n) worst-case complexity, better early termination.

## 5. Next spaced reviews - do not conflate study modes

**Mode B, deliberate Markdown review:** After the next new problem, revisit this log and especially the `i > farthest` *before update* invariant; record the actual review date. Creating or editing this file **does not count** as studying it.

**Mode A, next cold Java recall:** At least 24 full hours after the December 28 coding attempt, preferably **December 30-31**. Present only the LC55 statement and signature, no algorithm names or notes. Goal: derive and implement O(n)/O(1) in ~10-15 minutes without hints, correct on the **first** code submission. Record time, hints, edge cases, and independence. Do not advance a numbered spaced revision simply because I corrected my code several times today.

**Suggested recall tests, AFTER the next attempt:** `[2,3,1,1,4]` true; `[3,2,1,0,4]` false; `[0]` true; `[0,2,3]` false; `[2,0,0]` true; `[2,0,3,0,0,1]` true.
