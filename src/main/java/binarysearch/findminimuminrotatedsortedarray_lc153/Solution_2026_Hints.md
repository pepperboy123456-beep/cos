# LC 153 - Find Minimum in Rotated Sorted Array: 2026 Learning Log

**First 2026 attempt:** December 25, 2026  
**Current code:** [Solution_2026.java](Solution_2026.java)  
**2017 archive:** [PracticeIterative.java](PracticeIterative.java), [PracticeRecursive.java](PracticeRecursive.java)  
**Status:** Correct first 2026 implementation **after guidance**. **Not yet independently mastered.**  
**Duration:** Not recorded. No measured stopwatch duration was supplied.  
**Next spaced revision:** December 26, 2026 **or later, at least 24 full hours after the December 25 attempt**. Do not review the code or this file before attempting the revision.

## 1. Problem and constraints

Return the minimum element of an ascending, rotated, **distinct-element** integer array in **O(log n)** time. A rotation by the array length leaves it sorted. Input is nonempty.

Examples:

```text
[4, 5, 6, 7, 1, 2, 3] -> 1
[6, 7, 1, 2, 3, 4, 5] -> 1
[3, 4, 5, 1, 2]       -> 1
[11, 13, 15, 17]      -> 11
[2, 1]                -> 1
[5]                   -> 5
```

## 2. My independent reasoning before hints

I started from the difference between ordinary binary search (fully sorted) and a rotated sorted array. My first observation was that if **`a[low] > a[high]`**, the current range is not fully sorted; I should examine `mid` and focus on the part containing the smallest value. In the sample `[4,5,6,7,1,2,3]`, I noticed that the minimum was to the right of `7`.

I had **not** yet worked out a reliable general condition for choosing the half, whether to retain `mid`, or how to terminate. I explicitly said my code contained some ideas but no concrete algorithm. Do **not** record the final binary-search decision rules as independently discovered.

### My first submitted code - actual problems

The key portion was:

```java
while (low < high) {
    int mid = (low + high) / 2;
    if (a[low] < a[high]) {
        if (a[low] > a[low - 1]) {
            return a[low];
        } else {
            high = low - 1;
        }
    } else {
        if (a[low] < a[mid]) {
            low = mid + 1;
        } else {
            high = mid - 1;
        }
    }
}
return 0;
```

Actual issues:

1. **`a[low - 1]` can be out of bounds** when `low == 0`, including already sorted inputs. No predecessor check is needed to return the first element of an already sorted candidate range.
2. **`high = mid - 1` can discard the minimum** if `mid` itself is the minimum (for example, `[3,1,2]`).
3. **`return 0` is not a valid fallback**: for `[5]`, the while loop is skipped, yet the answer is `5`.
4. On `[4,5,6,7,1,2,3]`, the first iteration correctly moved `low` to index 4; the next iteration incorrectly moved `high` to 3 and returned 0.

My confusion about the first code trace was specific: when the assistant said `1 > 7` was false, I asked why `7` appeared. It came from **`a[low - 1] = a[3]`**, not `a[high]`.

## 3. Exact hints, examples, and explanations received

These were **provided during the session**, not independently recalled:

1. **After my first submission:** The review traced the failing input, pointed out the `a[low-1]` boundary error, `mid` potentially being discarded, and invalid `return 0`.
2. **Guiding question for `[4,5,6,7,1,2,3]`:** I was asked what the left half `[4,5,6,7]` implied. I said it was sorted, and **I independently concluded** it could be discarded because `a[high]` was already smaller.
3. **Second example:** `[3,4,5,1,2]` was offered to test whether discarding through `mid` was justified.
4. **Examples I explicitly requested:** With `a[low] > a[high]` held fixed, I asked for cases where `a[mid] > a[high]`, `a[mid] < a[high]`, and equality. I was given `[4,5,6,7,1,2,3]` for the first case and `[6,7,1,2,3,4,5]` for the second. Equality between `mid` and `high` is impossible while `mid < high` because LC 153 uses distinct elements.
5. **Direct algorithm hint:** When I asked what to do with `[6,7,1,2,3,4,5]`, I was explicitly told to discard the right portion **but keep `mid`**, using `high = mid`. This boundary choice was **guided**.
6. **Direct early-exit hint:** When I asked about `a[low] < a[high]`, I was told a fully sorted current candidate range permits `return a[low]`. I asked again whether that could be the final answer; the assistant confirmed it.
7. **Duplicate discussion:** I asked if the technique should also work with repeated values. I was shown the distinction from **LC 154**, including ambiguous equal-`mid`/`high` examples `[1,1,1,0,1]` and `[1,0,1,1,1]`. This is outside LC 153's distinct-element guarantee.
8. **After my second code submission:** The review pointed out that `a[low] < a[mid]` fails for `[2,1]` when `low == mid`. It explicitly suggested changing `<` to `<=`. It also explicitly suggested replacing `return 0` with `return a[low]`. These are **guided fixes**, not independently discovered.
9. **Boundary follow-ups I asked:** I asked whether `low > high` was possible and what would happen with `while (low <= high)`. We discussed why this specific `low < high` algorithm terminates with `low == high`; traditional target-search binary search can instead terminate with `low > high`. Simply switching this algorithm's condition to `<=` discards the final candidate.
10. **Midpoint arithmetic:** After I pushed the final code, I asked why `low + (high - low) / 2` is the same midpoint. The assistant explained algebraic equivalence for nonnegative indices and the risk of `int` overflow in `(low + high) / 2`. My committed code still uses the latter, which is safe for LC 153's array size.

## 4. My second version and minimal final corrections

My second submission already incorporated the guided reasoning about a sorted range, and retained `mid` when narrowing the upper bound:

```java
if (a[low] < a[high]) return a[low];

int mid = (low + high) / 2;
if (a[low] < a[mid]) {
    low = mid + 1;
} else {
    high = mid;
}
// ... initially return 0;
```

Two fixes were given explicitly:

```diff
- if (a[low] < a[mid]) {
+ if (a[low] <= a[mid]) {
      low = mid + 1;
  } else {
      high = mid;
  }

- return 0;
+ return a[low];
```

The corrected final code, as pushed by me on December 25:

```java
public int findMin(int[] a) {
    int low = 0;
    int high = a.length - 1;

    while (low < high) {
        if (a[low] < a[high]) {
            return a[low];
        } else {
            int mid = (low + high) / 2;

            if (a[low] <= a[mid]) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
    }
    return a[low];
}
```

**Correctness invariant:** The true minimum remains in the inclusive candidate interval `[low, high]`. Either the range is sorted and its first value is the answer, or we shrink the interval without losing the minimum.

## 5. Pointer diagrams - why the final boundaries work

### A. Minimum in the right portion

```text
Index:     0   1   2   3   4   5   6
Value:    [4,  5,  6,  7,  1,  2,  3]
           L           M           H

a[low] = 4, a[mid] = 7, a[high] = 3
The left portion cannot contain the minimum: it has values
at least 4, while a[high] is already 3.

low = mid + 1
                       L           H
                      [1,  2,  3]

Now a[low] < a[high], so return a[low] = 1.
```

### B. Minimum may be at `mid`, so keep it

```text
Index:     0   1   2   3   4   5   6
Value:    [6,  7,  1,  2,  3,  4,  5]
           L           M           H

a[low] = 6, a[mid] = 2, a[high] = 5

high = mid      (not mid - 1!)

Candidate interval:
Index:     0   1   2   3
Value:    [6,  7,  1,  2]
           L       M   H

Next, a[low] <= a[mid] (6 <= 7), so low = mid + 1 = 2.
Candidate interval is [1, 2]; it is sorted, so return 1.
```

### C. The crucial two-element edge case

```text
Index:       0   1
Value:      [2,  1]
             L   H
             M

mid == low, so a[low] == a[mid].
If the branch uses only '<', it wrongly sets high = mid = low
and discards 1. With '<=', it does:

low = mid + 1 = 1
low == high, loop ends, return a[1] = 1.
```

### D. Why this loop ends with equality, not crossed pointers

While `low < high`, the midpoint obeys `low <= mid < high`. Therefore:

- `low = mid + 1` can reach, but never exceed, `high`.
- `high = mid` can reach, but never go below, `low`.
- Thus each iteration shrinks the candidate interval while preserving `low <= high`. When the loop finishes normally, **`low == high`**.

By contrast, a traditional `while (low <= high)` lookup with `high = mid - 1` can cross pointers, representing an empty interval. Those loop forms have different invariants and should not be interchanged mechanically.

## 6. Complexity, edge cases, and verification

- **Time:** O(log n) worst case: each continuing iteration removes roughly half the candidates; the sorted-range check can stop earlier.
- **Auxiliary space:** O(1).
- **Constraints:** LC 153 guarantees nonempty input and **distinct** values; do not generalize these branching rules unchanged to LC 154 with duplicates.
- **Optional robustness improvement:** `int mid = low + (high - low) / 2;` avoids overflow for large nonnegative indices. This was **explained afterward**, not part of the committed code.

Suggested Java regression cases (the sample in `main` is `[4,5,6,7,1,2,3]`):

| Input | Expected |
| --- | ---: |
| `[5]` | 5 |
| `[2,1]` | 1 |
| `[1,2]` | 1 |
| `[3,1,2]` | 1 |
| `[4,5,6,7,1,2,3]` | 1 |
| `[6,7,1,2,3,4,5]` | 1 |
| `[11,13,15,17]` | 11 |

**Verification performed by the assistant:** The submitted algorithm was translated into a small JavaScript simulation and compared with the expected minimum across **5,050 rotations** of distinct sorted arrays of lengths 1-100; no failures were found. **This is not a claim that the user's Java class or these individual regression cases were executed with Java/JUnit.**

## 7. Comparison with preserved 2017 implementations (only after the new attempt)

The 2017 files were not revealed until I had submitted my final corrected 2026 attempt.

### 2017 `PracticeIterative.java`

Uses `while (low <= high)`, the early sorted-range return, `low = mid + 1`, and `high = mid`. Its loop may move `low` beyond `high` after the final candidate is reached, then returns `a[low]`. For `[2,1]`, this attempts `a[2]` and fails with `ArrayIndexOutOfBoundsException`. It can also return the wrong minimum for some rotations. The **2026 iterative version fixes the final-candidate invariant** by using `while (low < high)` and retaining `a[low]` at loop exit.

### 2017 `PracticeRecursive.java`

Also follows sorted-range checks and recursive narrowing, but handles the terminal crossed-boundary case using `if (low > high) return a[high]`. A separate simulated set of **5,050 rotations** passed. The recursive version is correct on those tests; it uses O(log n) call-stack space, unlike the 2026 O(1)-space iterative approach.

**Don't treat an old source file as proof of independent recall in 2026.**

## 8. Next revision - independent mastery check

**Revision #2 due:** **No earlier than 24 hours after the actual December 25 attempt** (calendar target December 26 or later).

Do **not** read this file, the old Java files, or the new Java file before attempting. From the problem statement alone:

1. Derive and implement an O(log n) iterative Java solution from scratch, **without prompts for the half-selection rule**.
2. Explain exactly why retaining or discarding `mid` is valid and why the loop terminates.
3. Independently cover an already-sorted array, one-element array, two-element rotation, and the case where `mid` is the minimum.
4. Measure elapsed time, record every hint (if any), and distinguish an initial correct independent attempt from a corrected guided result.
5. If successful without guidance, record independent mastery; otherwise shorten the next spacing and preserve the actual errors.

**Assessment at end of December 25:** First 2026 solve completed; user independently noticed sorted/rotated structure and a reason to discard one sorted portion, but the decisive branch rules and final edge-case fixes were guided. Not independently mastered.
