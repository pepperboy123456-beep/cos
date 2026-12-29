# LC 15 - 3Sum | Java revision notes

**Last Markdown-study review:** December 29, 2026 (active recall, followed by source review).  
**Java practice:** December 24-25, 2026; existing implementations edited and pushed on **December 29** after guidance. The December 29 edits were **not** a new cold/spaced coding attempt.  
**Mastery:** Both approaches recalled conceptually; guided corrections to duplicate handling and loop details mean **independent end-to-end mastery is not yet verified**.  
**Time to solution:** Not measured.  
**Source of truth:** [`Solution1_2026.java`](Solution1_2026.java) (hash table) and [`Solution2_2026.java`](Solution2_2026.java) (sorted two pointers). Complete Java methods belong in these files, not in this log.

## Problem and examples

Given an integer array, find all **unique triplets of values** that add up to zero, choosing three **distinct indices**.

```text
[-1, 0, 1, 2, -1, -4]  ->  [[-1, -1, 2], [-1, 0, 1]]
[0, 0, 0, 0]           ->  [[0, 0, 0]]
[1, 2, 3]              ->  []
```

There are two separate requirements:

1. **Index validity:** The selected elements must come from different positions (`i < j < k` is one convenient order).
2. **Unique value triples:** Different valid index combinations must not cause the same three values to appear twice in the output.

**The December 29 loop-bound change does not replace value deduplication.** For `[-1,-1,0,1,1]`, valid triples of indices `(0,2,3)` and `(1,2,4)` both obey `i < j < k` and even the *tightened* outer-loop bounds. Both represent the single output value triplet `[-1,0,1]`.

## 1. Hash-table approach | Solution1_2026.java

### Current algorithm

- Build `Hashtable<Integer,Integer>` from **value -> last index**. Later occurrences overwrite earlier ones.
- Visit pairs `i < j`; compute the needed third value `key = -(a[i] + a[j])`.
- Look up the last position `loc` of `key`. Accept it only if `loc > j`, so all three indices are distinct and ordered.
- Form the three-element result, **sort that result**, and insert it only if its canonical list has not already been seen in `HashSet<List<Integer>>`.

**Why only the last index is enough:** If *any* occurrence of a needed value is after `j`, the **last** occurrence is also after `j`. We do not need a list of all indices or a third nested loop.

### Current tight loop bounds, as pushed December 29

```java
for (int i = 0; i < a.length - 2; i++) {
    for (int j = i + 1; j < a.length - 1; j++) {
        // Lookup a third index k > j.
    }
}
```

```text
n = 5
indices:    0    1    2    3    4
                      i    j    k    <- last possible ordered triple
```

- `i < n-2` permits `i` through `n-3`; `j < n-1` permits `j` through `n-2`; this always leaves room for `k`.
- My previous wider bounds (`i < n`, `j < n`) were **also correct**, not a correctness bug. At `i = n-1`, the inner loop never begins because `j = n`; at `j = n-1`, no `loc > j` can exist. The tighter bounds simply avoid unnecessary iterations.
- These bounds do **not** rule out repeated values across different valid triples. The `HashSet` is still required by this implementation.

### Why `Collections.sort(result)` is needed **here**

Java `List.equals` (and therefore `HashSet<List<Integer>>` equality) compares values **in order**:

```text
Same value combination, different encounter order:
    [-1, 2, -1] != [-1, -1, 2]    // as Lists

After Collections.sort(result):
    [-1, -1, 2] == [-1, -1, 2]    // equal canonical keys
```

**Sorting standardizes the representation; the `HashSet` actually removes duplicates.** Sorting a triplet alone does not stop it being output multiple times.

### Actual mistakes and hints from earlier coding

- **Early `break` after the first match:** I initially stopped the `j` loop. This could drop distinct answers, e.g. `[-2,0,1,1,2]` contains both `[-2,0,2]` and `[-2,1,1]`. The `break` was removed (a commented remnant remains in the pushed source).
- **Deduplication strategy:** I independently suggested sorting each triplet and testing `output.contains(result)`. The reviewer **explicitly suggested a `HashSet`** because scanning a `LinkedList` of prior outputs costs more. I did **not** independently invent the set-based optimization in that first revision.
- **Adding to `seen` but forgetting `output`:** An earlier draft deduplicated but left the actual result list empty. Both insertions now happen.
- **December 29 recall:** I first thought repeated values might require storing **all** indices and wondered if that would make the solution O(n³). The reviewer reminded me that just the **last** index is sufficient, retaining expected O(n²) pair processing. I then inspected my existing source and tightened the bounds after discussion.

**Complexity:** Expected O(n²) time (O(1) expected hash lookup/insert per pair; three-element sorting is constant time). O(n) for the table, plus output and the deduplication set, potentially O(n²) stored results. Java `int` complement arithmetic can overflow on inputs outside LC15's published bounds; no change made for that optional robustness case.

## 2. Sorted two-pointer approach | Solution2_2026.java

### Current algorithm

1. Sort the entire input array with `Arrays.sort(a)`. This mutates the input.
2. For each fixed index `i` from `0` through `n-3` (`i < a.length-2`), **skip repeated `i` values** after their first occurrence.
3. Set `left = i+1` and `right = n-1`. While `left < right`, compare the sum of **all three values**: `a[i] + a[left] + a[right]`.
4. If the sum is negative, advance `left`; if positive, decrement `right`.
5. On zero, record the triplet; **skip adjacent duplicate values** on both sides, *then* advance `left` and `right` once more.

Unlike the hash solution, **the input is already sorted** and selected indices obey `i < left < right`, so each triplet is already in ascending value order. There is no need for `Collections.sort(result)` or a deduplication `HashSet`.

### Diagram A: A duplicate value is still allowed inside one triplet

```text
index:      0    1    2    3    4
value:     -1   -1    0    1    2
            i    L              R   -> [-1,-1,2], valid
```

- When `i=0`, `left=1` may legitimately use the second `-1`: **different index**, same value.
- On a *later outer-loop iteration*, `i=1` is skipped because `a[1]==a[0]`. That prevents duplicate *answers*, not the repeated values **within** a valid answer.
- The current source uses the short rule `if (i > 0 && a[i] == a[i-1]) continue;`. The outer `for` moves `i`; do **not** manually skip `i` inside that condition.

### Diagram B: Why one pointer step is not always enough after a match

```text
index:      0    1    2    3    4
value:     -2    0    0    2    2
            i    L              R   -> record [-2,0,2]

If we only do left++ and right--:
            i         L    R        -> same [-2,0,2] again!
```

My current code uses **`while` loops** *after finding a match* to skip all equal neighbors at `left` and `right`, **then** takes one final inward step with both pointers:

```java
while (left < right && a[left] == a[left + 1]) left++;
while (left < right && a[right] == a[right - 1]) right--;
left++;
right--;
```

In this pattern, the `while` conditions compare to the **next** left value / **previous** right value **before** the final step. Another valid pattern moves first and then skips by comparing with the last-visited neighbors. **Do not mix the comparison directions between those patterns.** The `left < right` guards also make neighboring accesses safe.

### Actual mistakes and refinements

- My earliest two-pointer code started `i` at **1**, incorrectly excluding `i=0`; this could lose `[-1,-1,2]`.
- In an early draft I skipped duplicates but **forgot to advance both pointers** after recording a match. If adjacent values differed, the same pointers would be revisited forever. This was corrected after review.
- I initially retained an unnecessary `HashSet`; sorted-pointer duplicate skipping makes it redundant.
- During December 29 notes recall, I initially discussed `left + right` and needed a reminder to consider **`a[i]`** in the three-value sum.
- On December 29, I first changed the outer bound from `i<n` to `i<n-1`, then to the tight `i<n-2` after discussion. All three bounds give correct results with `while(left<right)`; the tighter one simply skips futile outer iterations.
- I independently recognized during the review that this approach **doesn't have a HashSet**, unlike the hash-table method. The reviewer reinforced why merely moving each pointer once can still duplicate answers.

**Complexity:** O(n²) worst-case scan time after O(n log n) sorting; O(1) auxiliary space for the pointer scan (apart from sorting overhead and output). For extra robustness outside LC15 constraints, compute the three-number sum as `long` to avoid `int` overflow.

## 3. Comparison at a glance

| | Hash table | Sorted two pointers |
| --- | --- | --- |
| Source | [`Solution1_2026.java`](Solution1_2026.java) | [`Solution2_2026.java`](Solution2_2026.java) |
| Pair exploration | `i,j` loops + last-index lookup | Fixed `i`, then inward pointer scan |
| Tight outer bound | `i < n-2` | `i < n-2` |
| Duplicate answers | Sort *each triplet* and use `HashSet` | Skip repeated `i`, `left`, `right` |
| Expected/worst scan time | O(n²) expected | O(n²) worst-case |
| Extra memory | O(n) lookup + dedup/output storage | O(1) pointer scan + sorting overhead/output |
| Mutates input? | No | Yes |
| Interview preference | Useful alternative | Preferred |

## 4. Learning and review record

| When | Mode | What happened | Independence / gaps |
| --- | --- | --- | --- |
| Dec 24-25, 2026 | Java practice | Reconstructed two O(n²) approaches, submitted Java, corrected break, result-list insertion, pointer/duplicate mistakes | Both approaches recalled; **HashSet was explicitly suggested**, and precise dedup rules required help |
| Dec 29, 2026 | **Markdown-study review** | Recalled both approaches aloud; worked through index bounds, last-index lookup, duplicate values, pointer skipping and `Collections.sort(result)` | Stronger recall, but needed clarifications. **Does not count as a coding revision** |
| Dec 29, 2026 | Source inspection and edit | Looked at existing Java; tightened both loop bounds; pushed both files and had them checked | Guided source review/edits, **not cold reimplementation** |

**Current state:** Both currently pushed Java implementations are correct for LC15 constraints. **Independent, delayed, end-to-end Java mastery is not yet demonstrated.** Solution speed and help-free first-submission performance have not been measured.

## 5. Next delayed Java test (separate from notes study)

- After a meaningful delay from this December 29 source/notes exposure, reconstruct the **sorted two-pointer** approach without opening source or notes. Honor the minimum **24-hour** separation from the previous coding attempt; this is a recall test, not another immediate correction.
- Measure elapsed time and hints. Test `[-1,-1,2]`, `[-2,0,0,2,2]`, `[0,0,0,0]`, `[-4,-1,-1,0,1,2]`, and `[-2,0,1,1,2]`.
- **Mastery targets:** Correct outer bounds, duplicate handling for `i`/both pointers, correct movement after a match, no unnecessary `HashSet`; explain how index uniqueness differs from value-triplet uniqueness.
- Keep notes-only review dates separate from numbered Java attempts; do not label guided edits as an independent revision.
