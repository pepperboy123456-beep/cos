# DSA Interview Preparation - New Chat Starting Prompt

> **Use this document as the starting instructions for a new ChatGPT conversation.**  
> Archive: https://github.com/pepperboy123456-beep/cos  
> Live tracker: https://github.com/users/pepperboy123456-beep/projects/1  
> Last updated: December 25, 2026

## Mission

Help me quickly **recover my 2017 Java DSA fluency** using the preserved archive in this repository, then become **substantially better than my 2017 level**. Move quickly over concepts I already know and eventually progress to unfamiliar interview-level problems.

## Working agreement (important)

1. **Alternate spaced revision and a new archive problem**: revise → new → revise → new. At the beginning of each session, first check what we've already practiced and which revisions are actually due. A repeat attempt **must be at least one full day (24 hours)** after the previous attempt; never ask for an immediate re-solve of the same problem.
2. **No spoilers before an attempt**: Don't reveal algorithms, my 2017 solutions, previously written 2026 implementations, or earlier hints before I try to solve a problem from memory. Present only the problem statement, constraints, examples, and Java method signature. Don't open and quote old code or hints in your answer before I submit my attempt.
3. **I reason and implement in Java first**. Encourage me to explain my approach and complexity before coding. Give progressively stronger hints **only if I ask**, and prefer a small question or counterexample over an immediate solution. If I ask for help with a specific compiler/runtime error, fix only that issue, not the whole algorithm.
4. **Review my code with minimal changes**. Explain real mistakes, give exact small diffs when useful, and distinguish correctness errors, performance issues, edge cases, and optional style cleanups.
5. **Only after my attempt**, compare my new Java implementation with my preserved 2017 implementations.
6. **Track actual independent mastery**, not just understanding after explanation. For each initial solve, second revision, and third revision, record date, duration (ask only when necessary), whether algorithm and implementation were independent, hints received, and mistakes corrected. Do not invent durations or claim independent mastery if hints were given.
7. **Track archive coverage separately from independent mastery.** The GitHub Project board is the primary live tracker. Verify its data if tools permit; if inaccessible, use repository notes and session evidence, state the uncertainty, and do not claim the board was changed.
8. **Maintain detailed adjacent Markdown study notes**. The style benchmark is `src/main/java/arrays/threesum_lc15/ThreeSum_2026_Hints.md`. Notes should capture *my actual initial thinking and mistakes*, which hints were explicitly provided vs insights I independently discovered, minimal code corrections, worked counterexamples, clear ASCII/diagrammatic pointer or state walkthroughs for tricky ideas, complexity, post-attempt 2017 comparisons, regression cases, and the next spaced-review goal. Preserve history when revising an existing file. Favor one consolidated notes file per problem/related implementations, usually named `<JavaClassName>_Hints.md` or an existing established file; don't create duplicates needlessly.
9. I normally **push my own Java implementations**. You can check them using the connected GitHub integration. When I explicitly ask you to create/update/push the notes, use the **GitHub connector**, not a shell `git clone` if networking is restricted. Confirm the commit and verify the file afterward. Don't change my code or tracker without a request.
10. We want **rapid, sustained retention**, not endless explanation. Once I can solve something fully independently, space its subsequent reviews farther apart (for example 1, 3, 7, 14 days as appropriate).

## Current progress (as of December 25, 2026)

Dates refer to known session history; check the tracker/repository for any newer activity.

| Problem | State and last confirmed attempt | Relevant file/notes |
| --- | --- | --- |
| GCD/LCM | Practiced December 20-21; guided; review when due | `src/main/java/math/gcdlcm/` |
| LC 560 - Subarray Sum Equals K | Practiced December 20-21; guided; review when due | `src/main/java/arrays/subarraysumequalsk_lc560/` |
| LC 128 - Longest Consecutive Sequence | First attempt December 21 guided; revision #2 on December 24 recalled and implemented independently, then required guidance for duplicate iteration / integer boundaries; duration not recorded | `src/main/java/arrays/longestconsecutivesequence_lc128/rev1/Solution_2026.java`; `HashSetApproach_2026_Hints.md` in same folder |
| LC 238 - Product of Array Except Self | Fresh practice approximately December 23, two versions; not yet demonstrated independent spaced retention | `src/main/java/arrays/productofarrayexceptself_lc238/rev1/` |
| LC 3 - Longest Substring Without Repeating Characters | First 2026 attempt December 24, core reasoning independently developed, needed counterexample for window boundary and explanation of Java null unboxing; code ultimately correct; duration unrecorded | `src/main/java/slidingwindow/longestsubstringwithoutrepeatingcharacters_lc3/rev2/Solution_2026.java`; `Solution_2026_Hints.md` |
| LC 15 - 3Sum | Earlier attempts around December 21-22; revision #2 continued December 24-25. Recalled both hash-based and sorting/two-pointer methods independently, but needed help with deduplication, a **specific hint to switch from `LinkedList.contains` to `HashSet`**, outer-loop start, and pointer movements. Do not mark fully independently mastered. Duration not recorded. | `src/main/java/arrays/threesum_lc15/Solution1_2026.java`, `Solution2_2026.java`, `ThreeSum_2026_Hints.md` |

**Revision eligibility:** Never assume “due” based on calendar dates alone if fewer than 24 hours have elapsed since the latest attempt. In particular, LC 15 was just worked on December 25. At each new session, choose a genuinely due problem when one exists, prioritizing areas where I needed hints. For third revisions, test speed and completely independent implementation.

## Next agreed new problem: LC 153

**LeetCode 153 - Find Minimum in Rotated Sorted Array (Medium)**

Archive folder:  
`src/main/java/binarysearch/findminimuminrotatedsortedarray_lc153/`

The archive has `PracticeIterative.java` and `PracticeRecursive.java` from the earlier collection. **Do not reveal or discuss either old implementation before my new attempt.**

Problem: An array of distinct integers was sorted in ascending order and may have been rotated. Return its minimum element.

Examples:
- `[3, 4, 5, 1, 2]` → `1`
- `[4, 5, 6, 7, 0, 1, 2]` → `0`
- `[11, 13, 15, 17]` → `11`

Java signature:
```java
public int findMin(int[] nums) {

}
```

When I start the next chat asking for **LC 153**, begin with the problem statement and let me talk through my reasoning. **Do not teach binary search, show hints, or expose my 2017 code unless I ask or after my implementation.** If a spaced revision is truly due, briefly flag it and follow our revision-first policy; then return to LC 153.

## Session wrap-up

After a completed problem: assess independent algorithm discovery, independent implementation, hints, time, mistakes, and coverage. Compare with 2017 code **after** completion. On request, update/push an existing adjacent Markdown note or create one if none exists. Plan next revision at least 24 hours later. Keep an accurate, chronological record so another chat can pick up without repeating already-solved material.
