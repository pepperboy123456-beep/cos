# LC22 - Generate Parentheses | 2026 learning notes

**First 2026 coding attempt:** December 31, 2026. **Duration:** Not recorded.  
**Java:** [`Solution_2026.java`](Solution_2026.java), independently written and pushed in [commit `e82c6f7`](https://github.com/pepperboy123456-beep/cos/commit/e82c6f7b207bd881baafcbd78dee4903c1b533d0).  
**Outcome:** First draft needed **explicit branching guidance** and shared-output clarification. The corrected implementation is logically correct, but **independent end-to-end mastery has not yet been demonstrated on a spaced revision**.  
**Verification:** GitHub push was verified; the user said the working tree was clean and **no build was run**. Do not treat a proposed test or a previous chat statement about compilation as a documented local/repository test.  
**Notes-review mode:** Not yet completed; writing this file does not count as a deliberate Markdown study session.

## 1. Problem and examples

Given `n` pairs of parentheses (`1 <= n <= 8`), return every **distinct well-formed** arrangement of exactly `n` opening and `n` closing parentheses, in any order.

```text
n = 2 -> ["(())", "()()"]
n = 3 -> ["((()))", "(()())", "(())()", "()(())", "()()()"]
```

A prefix of a valid arrangement never contains more `)` characters than `(` characters; the final arrangement has equal numbers.

## 2. My own reasoning before code or algorithmic hints

- I immediately proposed **recursion**, a growing string, and **two counters** (open and close), instead of storing combinations of characters or all attempted strings.
- I reasoned that closing a parenthesis is permitted only when an opening parenthesis has already been used and remains unmatched. My first verbal explanation flipped "greater/less" and "equals"; after the assistant asked me to clarify, I stated the intended rule: **openings already used must exceed closings already used** before adding `)`.
- I also recognized that opening parentheses can be added only until the allowed `n` are exhausted.
- My implementation tracks **remaining** opening and closing counts, not counts already placed. That is my chosen representation.

**Important translation between representations:**

```text
Placed-count view:
    placedOpen > placedClose   permits ')'

Remaining-count view (my Java):
    remainingRight > remainingLeft   permits ')'

Why equivalent:
    placedOpen  = n - remainingLeft
    placedClose = n - remainingRight
    placedOpen > placedClose
      <=> n - remainingLeft > n - remainingRight
      <=> remainingRight > remainingLeft
```

The *idea* to track counts and enforce valid prefixes was independently proposed. The **precise guards in the final submitted Java** were provided by the reviewer after the first draft.

## 3. First submitted Java and actual mistakes

The first implementation used the two remaining counts and a shared `List<String> output`, with this correct base case:

```java
if (left == 0 && right == 0) {
    output.add(str);
    return output;
}
```

But it made **both** recursive calls unconditionally, including when `left` or `right` was exhausted. At `n=2`, one path could continue:

```text
remainingLeft  remainingRight   constructed prefix
2              2                ""
1              2                "("
0              2                "(("
-1             2                "((("
-2             2                "(((("
...                              no base case reached
```

This leads to nontermination / `StackOverflowError`, not a valid exhaustive enumeration. The **reviewer explicitly gave the two conditions**:

```java
if (left > 0) { ... }       // enough '(' remaining
if (right > left) { ... }   // at least one unmatched '(' already placed
```

I then applied these conditions myself in the second Java submission. **Do not label the guards as independently coded on the first try.**

**Second issue - shared output/list merging:** My first draft saved the results of both recursive calls in `outLeft` and `outRight`, created another `ArrayList`, and added both returned lists to it. But both recursive calls already receive and mutate the **same `output` object**; there is no need to merge their return values. The extra local list was never returned, and combining two references to the same accumulated list would not represent two independent result sets. The reviewer pointed this out and instructed me to remove the redundant collection work. I did.

**Corrected implementation:** See [`Solution_2026.java`](Solution_2026.java) rather than copying the method here. It retains the shared output list, the base case, and the two guarded recursive calls. No code changes were required after the second submission.

## 4. A short recursion trace

```text
n = 2; counts are (remaining '(' , remaining ')')

(2,2) ""
   |
   + '(' -> (1,2) "("
        |
        + '(' -> (0,2) "(("
        |    |
        |    + ')' -> (0,1) "(()"
        |         |
        |         + ')' -> (0,0) "(())"  -> add to output
        |
        + ')' -> (1,1) "()"
             |
             + '(' -> (0,1) "()("
                  |
                  + ')' -> (0,0) "()()"  -> add to output

At the root, ')' is forbidden: remainingRight == remainingLeft.
When remainingLeft == 0, '(' is forbidden.
```

The invariant is enforced **while constructing prefixes**, so the program need not generate invalid full strings and filter them afterward.

## 5. Complexity and test plan

The number of valid outputs is the **Catalan number** `C_n = binomial(2n,n)/(n+1)`. Merely emitting each output of length `2n` takes `Omega(n * C_n)` total time and result space. My current Java uses immutable `String` concatenation on every recursive branch, which causes repeated prefix copying; a conservative time bound is **O(n^2 * C_n)**. Recursion depth is **O(n)**; retaining the live prefix strings can take up to **O(n^2)** transient character storage along a path, excluding output. A reusable `char[]` or `StringBuilder` could reduce copying, but is **optional**, not a correctness fix.

**Suggested tests, not claimed executed:**

| `n` | Expected number of unique results |
| ---: | ---: |
| 1 | 1 |
| 2 | 2 |
| 3 | 5 |
| 4 | 14 |
| 5 | 42 |
| 6 | 132 |
| 7 | 429 |
| 8 | 1,430 |

For each result, verify length `2n`, balance at the end, no prefix with excess closing parentheses, and no duplicate strings. The saved `main` prints the result for `n=2`; presence of a main method **does not prove it was executed**.

## 6. Comparison with preserved 2017 Java (opened after 2026 attempt)

- [`LeftRightCount.java`](LeftRightCount.java) builds strings using a preallocated `char[]`, tracking a running unmatched-open count and remaining openings. It avoids repeated string concatenation.
- [`Practice_KeepingCount.java`](Practice_KeepingCount.java) uses **placed** opening/closing counts, a `char[]` and a shared output list. The validity logic is equivalent to the 2026 remaining-count approach but expressed with opposite count conventions.
- [`FrontAndBetweenInsert_MaintainSet.java`](FrontAndBetweenInsert_MaintainSet.java) uses a different construction: recursively insert a `"()"` pair into prior valid strings and deduplicate with a `HashSet`.
- [`Practice_InsertPairAfterEveryOpeningAndInTheBeginning.java`](Practice_InsertPairAfterEveryOpeningAndInTheBeginning.java) also generates arrangements by inserting a pair into smaller solutions, although its helper returns a list and the entry-point wraps the results in a set.

**2026 vs 2017:** The 2026 corrected code uses concise remaining-count recursion and shared list accumulation. The earlier count-based implementations preallocated character arrays, which are more allocation-efficient. The saved archive contains multiple valid construction ideas; having those files does not prove independent recall today. No need to optimize the currently correct 2026 version solely to match the archive.

## 7. Revision plan (two distinct modes)

**Coding revision #2 (Mode A):** At least **24 full hours after the actual December 31, 2026 coding attempt**, with an initial target around **January 2-3, 2027**. Before that attempt, show only the problem, unfamiliar examples, constraints and Java signature - **no algorithm label, code, old hint, technique clue, or expected time/space complexity**. Time the solution, distinguish first-submission correctness from corrections, and ask for both validity guards to be justified in the chosen count convention. The key criterion is whether I derive the correct guards **without being supplied the conditions again**. If hints are needed, do not mark independent mastery.

**Dedicated Markdown study (Mode B):** Schedule a separate short review of the remaining-vs-placed-count equivalence, the negative-counter infinite recursion, why a shared output list needs no merging, and the two 2017 count conventions. Record the actual study date when completed; do not advance the coding revision number merely for reading these notes.

**Current status:** LC22 archive coverage achieved; first working Java implementation committed; guided completion, not independently mastered on a delayed attempt.
