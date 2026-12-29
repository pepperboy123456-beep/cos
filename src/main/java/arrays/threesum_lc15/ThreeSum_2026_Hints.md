# LC 15 - 3Sum: 2026 Revision Notes

**Latest Markdown-study revision and code review:** December 29, 2026  
**Previous coding attempts:** December 24-25, 2026 (latest coding revision; not independently mastered)  
**Files:** [Solution1_2026.java](Solution1_2026.java) (hash table), [Solution2_2026.java](Solution2_2026.java) (sort + two pointers)  
**Revision status:** Both approaches recalled and implemented; duplicate handling needed guidance. **Not yet independently mastered.**  
**Time to solve:** Not measured.  
**Next spaced attempt:** At least one full day after this attempt (December 26 or later if the last attempt was December 25).

## 1. What I recalled independently

I could explain **two O(n²) approaches from memory**, without opening the older code:

1. For each ordered pair of indices `i < j`, look up the necessary third value in a hash table, with its index strictly after `j`.
2. Sort, fix one value at `i`, and move `left` and `right` depending on the three-number sum.

The tricky part wasn't finding a sum of zero. It was ensuring that each **triplet of values** appears only once, while still allowing repeated values at **different indices** (such as `[-1, -1, 2]`).

---

## 2. Solution 1 - Hash table + two loops

**Current file:** `Solution1_2026.java`

### Algorithm

- Build `Hashtable<Integer,Integer>` mapping each number to its **last** index.
- For each `i` and each `j > i`, compute `key = -(a[i] + a[j])`.
- Accept a candidate only if `table.getOrDefault(key, -1) > j`. Thus its indices obey `i < j < k`.
- Sort the three values in the candidate triplet; add it to `HashSet<List<Integer>> seen` and to `output` only if new.

Storing the **last** index is sufficient: if any occurrence of `key` comes after `j`, the last occurrence also comes after `j`.

### What I got wrong during this revision

**1. An early `break`:** My first version stopped the inner `j` loop after the first match for a fixed `i`. That drops other valid answers. For `[-2, 0, 1, 1, 2]`, both `[-2, 0, 2]` and `[-2, 1, 1]` are valid. **I removed the `break`.**

**2. Confusing unique index triples with unique value triples:** The condition `k > j` avoids reusing indices, but duplicate values at different indices can still produce identical answers. For `[-1, -1, 0, 1, 1]`, `[-1, 0, 1]` must appear just once.

**3. Duplicate detection - I needed a hint to use a HashSet:** I independently proposed sorting each triplet and checking `output.contains(result)` to avoid duplicate answers. I **did not independently think of using a HashSet**. The review pointed out that `LinkedList.contains` scans the previous results and **explicitly suggested `HashSet<List<Integer>>`** for expected O(1) duplicate checks. After that hint, I understood the difference and implemented the set-based approach. **Record this as a hint received, not independent discovery.**

**4. Forgot to add to `output`:** One draft called `seen.add(result)` but forgot `output.add(result)`. The actual output list stayed empty.

My final version uses:
```java
Collections.sort(result);
if (!seen.contains(result)) {
    seen.add(result);
    output.add(result);
}
```
Or, equivalently and more concisely:
```java
Collections.sort(result);
if (seen.add(result)) {
    output.add(result);
}
```

### Complexity

- **Time:** O(n²) expected for pairs, hash lookups, and deduplication; sorting three elements is constant work.
- **Space:** O(n) for the lookup table, plus up to O(n²) for unique triplets and the deduplication set.
- **Boundary note:** `-(a[i] + a[j])` can overflow `int` for extreme values. This is an optional robustness fix not yet made to the saved code.

---

## 3. Solution 2 - Sort + two pointers (preferred interview version)

**Current file:** `Solution2_2026.java`

Sort `a` first. For each fixed index `i`, start `left = i + 1` and `right = a.length - 1`.

- Sum too small? `left++` to try a larger value.
- Sum too large? `right--` to try a smaller value.
- Sum zero? Record the triplet **once**, skip any repeated values at `left` and `right`, then move both pointers inward.

Unlike the hash approach, the sorted array lets us **prevent duplicates while scanning**, without storing a separate `HashSet` of triplets.

### Diagram A - Why skipping duplicate `i` does not lose `[-1, -1, 2]`

```text
index:     0    1    2    3    4
value:    -1   -1    0    1    2
           i    L              R     (i = 0)
```

- At `i = 0`, the duplicate check is false because `i > 0` is false.
- `left = 1` legitimately points to the **second -1** and `right = 4` points to `2`.
- `-1 + -1 + 2 = 0`: **record `[-1, -1, 2]`**.
- Only **later**, when the outer loop reaches `i = 1`, do we skip that second `-1` *as the fixed `i`*.

```java
if (i > 0 && a[i] == a[i - 1]) {
    continue;
}
```

`continue` skips **the current outer-loop iteration**. It does *not* prevent equal values at the distinct `i` and `left` indices.

### Diagram B - Why `left` and `right` duplicates are skipped after a match

```text
index:      0    1    2    3    4
value:     -2    0    0    2    2
            i    L              R   => -2 + 0 + 2 = 0
                 ^              ^
                 record [-2, 0, 2]
```

If we only advanced once, we would land on the same values:

```text
index:      0    1    2    3    4
value:     -2    0    0    2    2
            i         L    R         => again [-2, 0, 2] (duplicate!)
```

Instead, **my implementation skips adjacent duplicate values before the final one-step pointer moves**:

```text
After recording the first match:
  left:  index 1 (0)  -> skip equal next 0 -> index 2 (0)
  right: index 4 (2)  -> skip equal prev 2 -> index 3 (2)
  then:  left++ -> 3; right-- -> 2; pointers cross, stop.
```

The matching portion of my code is:

```java
while (left < right && a[left] == a[left + 1]) {
    left++;
}
while (left < right && a[right] == a[right - 1]) {
    right--;
}
left++;
right--;
```

Another equally valid pattern is to **move both pointers first**, then compare with their just-visited neighbors: `a[left] == a[left - 1]` and `a[right] == a[right + 1]`. **Do not mix the two patterns' comparison directions.**

### What I got wrong during this revision

1. **Started the outer loop at `i = 1`.** It must start at `i = 0`. Otherwise the first value is never fixed, which can lose `[-1, -1, 2]`.
2. **Skipped duplicates but forgot to advance both pointers after a match.** If neither neighboring value repeats, the pointers stay put and the loop never ends. Adding `left++` and `right--` after the duplicate-skipping loops fixes it.
3. **Initially retained a `HashSet`.** It worked, but was unnecessary once the duplicate-skipping rules were understood.
4. **Took multiple explanations to understand repeated -1s.** The breakthrough: skipping a value as a *future fixed `i`* does not stop it from appearing as `left` during an earlier `i` iteration.

**Exact rule to retain:**

| Pointer | When we skip duplicates | Why |
| --- | --- | --- |
| `i` | At the beginning of a new outer iteration, when `a[i] == a[i-1]` | A previous `i` already explored this fixed value |
| `left` | **After recording a match**, skip repeated values while moving right | Same fixed `i` and same left value would repeat that answer |
| `right` | **After recording a match**, skip repeated values while moving left | Same fixed `i` and same right value would repeat that answer |

**Don't skip arbitrary duplicates across different pointer roles.** Duplicate *values* inside one valid triplet are allowed if their *indices* differ.

### Complexity and small cleanup

- **Time:** O(n²), including sorting.
- **Auxiliary space for the pointer scan:** O(1), excluding sorting implementation overhead and result storage.
- `Collections.sort(result)` is unnecessary because `a` is sorted and `i < left < right`.
- The saved file still imports `Collections` and `HashSet`, though it does not use them.
- For robustness against Java `int` overflow, calculate the sum once as `long sum = (long) a[i] + a[left] + a[right];`; the saved code currently uses `int` arithmetic.

---

## 4. Comparing the approaches

| | Hash table: `Solution1_2026` | Two pointers: `Solution2_2026` |
| --- | --- | --- |
| Core technique | Find third value with a last-index lookup | Sort and search from both ends |
| Time | O(n²) expected | O(n²) |
| Duplicate handling | Sort each triplet; `HashSet<List<Integer>>` | Skip repeated `i`, `left`, `right` |
| Extra dedup space | Up to O(n²) | O(1) |
| Mutates input? | No | Yes, `Arrays.sort(a)` |
| Interview preference | Good alternative | Preferred |

## 5. Next revision - independent mastery check

**Revision #3:** At least a full day after this attempt. Don't read this file or either solution before trying.

1. Explain both methods without hints; implement the **two-pointer solution first**.
2. Test `[-1, -1, 2]`, `[-2, 0, 0, 2, 2]`, `[0, 0, 0, 0]`, `[-4, -1, -1, 0, 1, 2]`, and `[-2, 0, 1, 1, 2]`.
3. Measure elapsed time; record whether any hint was needed and whether the final implementation required correction.
4. The specific mastery target is **independent, correct duplicate handling**, not just recalling the two-pointer movements.

**Current assessment:** I recalled both algorithms independently and wrote working versions, but needed several guided corrections around deduplication and pointer advancement. Treat this as progress, **not yet a clean independent solve**.


## 6. Deliberate Markdown revision - December 29, 2026

**Mode:** Notes-only active recall and explanation, **not** a Java coding revision. **Time:** Not recorded. **Last notes review:** December 29.

- Before looking at implementation, I independently recalled both the pair + lookup approach and sorting with two pointers.
- **Index bounds:** Initially uncertain, but reasoned out that for `i < j < k < n`, the outer loop uses `i < n - 2`, and the inner pair loop uses `j < n - 1`.
- **Hash-table variant:** I first suggested storing all indices for each value and worried that processing many repetitions could lead to O(n³) work. The reviewer reminded me that storing **only the last index** per value suffices: if any occurrence is after `j`, the last occurrence is too. I independently recalled using a `HashSet` to remove duplicate triplets for this approach.
- **Sorted two-pointer variant:** I recalled moving `left` and `right` according to the sum, and skipping repeated fixed `i` values. I initially discussed `left + right` rather than explicitly including `a[i]`; reviewer corrected that the three-value sum is tested.
- **Deduplication:** I recognized during the discussion that unlike the first approach, the sorted two-pointer solution does **not** need a `HashSet`. The reviewer clarified that merely incrementing each pointer once after finding a match can still repeat `[-2,0,2]` for `[-2,0,0,2,2]`. Skip adjacent repeated values, then advance.
- **Assessment:** Strong conceptual recall of both techniques; loop details and precise duplicate skipping still need independent Java verification. **Not independently mastered end-to-end.**

**Next:** Delayed **cold Java** attempt, at least 24 hours after the previous Java coding attempt, **without reading this note immediately beforehand**. Track speed, hints and first-submission correctness. Today's notes-only review does not advance any coding revision number.

### Why `Collections.sort(result)` matters in the hash-table solution

During the December 29 review I asked why we sort each three-element result. Different `i, j, k` choices can discover the **same three values in different orders**. Java compares `List<Integer>` objects **in element order**, so `[-1,2,-1]` and `[-1,-1,2]` are unequal and would both survive in `HashSet<List<Integer>>`. Sorting each triplet first canonicalizes both to `[-1,-1,2]`, so the set can detect duplicates.

```text
Hash-table approach (original input not sorted):
  [-1, 2, -1]  -> sort -> [-1, -1, 2]
  [-1, -1, 2]  -> sort -> [-1, -1, 2]
  Both have the same canonical list key -> one result.

Sorted two-pointer approach:
  Arrays.sort(input) already guarantees a[i] <= a[left] <= a[right].
  No per-triplet Collections.sort needed; skip duplicate pointer values instead.
```

**Distinction:** `Collections.sort(result)` standardizes triplet order; the `HashSet` actually removes duplicates. Sorting alone does **not** deduplicate output.

## 7. Follow-up code review and corrected bounds - December 29, 2026

After the notes-only exercise, I opened both existing Java implementations, reviewed their loop bounds, and **pushed changes myself**. These edits occurred **after reviewing explanations and source**, so they are **not** a cold Java coding revision and do **not** establish independent delayed mastery.

- **Hash-table solution** [`Solution1_2026.java`](Solution1_2026.java): The old bounds (`i < n`, `j < n`) were already **correct**, because the inner loop cannot run when `i = n-1`, and `loc > j` cannot succeed when `j = n-1`. I explicitly asked why they were valid, then tightened them to `i < n-2` and `j < n-1` to avoid pointless pairs. Remember: `i < j < k < n`.
- **Two-pointer solution** [`Solution2_2026.java`](Solution2_2026.java): I revised the outer bound first to `i < n-1`, then to the tight `i < n-2` after review. No logic bug in the wider bounds; they only caused extra, useless iterations. I kept the `while` loops that skip matching neighboring left/right values **after a found triplet**, followed by one final `left++` and `right--`. Simple single-step moves alone can repeat the same values.
- **Key distinction I articulated:** The pair + lookup approach needs a `HashSet` of sorted triplets to deduplicate; the sorted two-pointer approach does not, because duplicate values are skipped during the scan.
- **Pushed source verification:** Both files now contain the tightened bounds and correct deduplication logic. Both are O(n²) expected/worst-case scan time respectively; the hash solution uses extra storage for keys/deduplication, whereas two pointers need no separate deduplication set.
- **Optional cleanup left untouched:** Unused imports in both Java files; a commented `break` in the hash solution. No correctness reason to edit them.
- **Outcome:** Stronger understanding of why both original and tightened bounds are correct, and why skipping duplicate neighbors requires `while`, not a single unconditional step. **Independent end-to-end Java mastery still untested today.** Duration not recorded.

**Next:** Delayed Java reconstruction without reviewing these notes or files directly beforehand. Track whether the loop bounds, skipping repeated `i`, and skipping `left`/`right` after a match all come back without hints.
