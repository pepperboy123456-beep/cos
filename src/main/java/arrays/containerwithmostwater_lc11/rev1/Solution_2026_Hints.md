# LC 11 - Container With Most Water: 2026 Learning Log

**First 2026 attempt:** December 27, 2026  
**Current implementation:** [Solution_2026.java](Solution_2026.java), pushed in [commit 9d603c2](https://github.com/pepperboy123456-beep/cos/commit/9d603c248a17d5c3fd835496cc0a7085dbcc060e)  
**Preserved archive:** [ContainerWithMostWater_LC11_n2_TLE.java](ContainerWithMostWater_LC11_n2_TLE.java), [ContainerWithMostWater_LC11.java](ContainerWithMostWater_LC11.java), [Practice.java](Practice.java)  
**Initial-solve duration:** Not recorded.  
**Latest conceptual follow-up:** December 29, 2026 - independently restated the "might as well" rationale after a fresh explanation; **not** a spaced Java revision.  
**Outcome:** Correct final two-pointer implementation **after explicit algorithm guidance and two code corrections**. Not yet demonstrated as an independently recalled spaced solution.  
**Verification:** Final code inspected against the pushed GitHub file. **The user reported no build run**; no Java compilation, JUnit run, or execution of the pushed class is claimed in this log.

## 1. The problem

Given `height[i]` for vertical lines at indices `i`, choose two lines to maximize the water held between them. The distance between their indices is the width; the **shorter** line caps the water height. No tilting.

```text
area(i, j) = (j - i) * min(height[i], height[j])  for i < j

height = [1,8,6,2,5,4,8,3,7] -> 49
height = [1,1]                 -> 1
height = [4,3,2,1,4]           -> 16
height = [1,2,1]               -> 2
```

The output is **one integer** (the maximum area), not an array.

## 2. What I reasoned independently, before hints

I immediately noticed that there are **two competing dimensions**:

- Two very tall lines next to each other can beat shorter lines that are far apart.
- Conversely, medium-height lines far apart can beat taller ones that are close together.
- Simply remembering the tallest line seen so far is insufficient, because the width also matters.

I proposed the **correct O(n²) brute force**: for each starting index `i`, consider each later index `j`, calculate `(j-i)*min(height[i],height[j])`, and track the maximum. This approach takes O(n²) time and O(1) extra space.

I considered whether dynamic programming could store useful information about a best previous line, but correctly saw that a single tallest candidate does not capture both width and height. **I did not independently derive the linear-time elimination rule at this stage.**

## 3. Exact progression of hints and questions

These ideas were provided during the session. **Do not present them as independently discovered.**

1. **First small hint, requested by me:** The assistant offered `[2,5,3,4,6]` and fixed the outermost lines: left height 2 at index 0, right height 6 at index 4. It asked whether keeping index 0 fixed and moving the right endpoint inward could improve area 8.
2. **I requested a diagram and explanation.** The assistant traced what happens while left stays at height 2:
   ```text
   height:      [2, 5, 3, 4, 6]
   right index:  4  3  2  1
   width:        4  3  2  1
   area:         8  6  4  2  (left remains index 0)
   ```
   As long as that left endpoint stays at height 2, the limiting height cannot exceed 2 and the width keeps shrinking.
3. **My partial inference:** I asked whether, at every index, maximum water might be `height[i]*(length-1-i)`. The assistant clarified that a candidate using the rightmost line is `(n-1-i)*min(height[i],height[n-1])`. That is the area of **one particular pair**, not the global optimum. For `[2,5,3,4,1]`, pairs with the last line give at most 4, while pair (1,3) yields 8.
4. **Direct algorithm hint:** When asked which endpoint to discard, I said I did not know. The assistant then **explicitly told me to move the pointer at the shorter line**, because width shrinks either way and only replacing the limiting shorter line can offer a larger effective height. It also disclosed the O(n)-time, O(1)-space scan.
5. **My understanding afterward:** I summarized: *"so the width decreases any way, might as well take the bigger height?"* The assistant clarified the more precise rule: **discard the shorter endpoint**, not blindly choose the globally tallest value. I then implemented the algorithm in Java.

### Why `left++` or `right--`? - the "might as well" intuition (December 29 follow-up)

**My own intuition:** *"We're moving closer and using the width anyway, so at that point we might as well keep the longer [taller] bar, because that could potentially help later."*

This is a useful way to remember the choice **as long as "keep the taller bar" means retain the taller *current boundary*, not search for the globally tallest bar or automatically assume the next pair is better.**

- Either pointer movement **shrinks the width** `right - left`.
- If the left bar is shorter, keeping it while moving the right pointer **cannot increase the limiting height**: the pair's height remains at most `height[left]`, and the width is smaller.
- Therefore, no future narrower pair **with this same shorter left endpoint** can beat the pair we just evaluated. We can discard that left endpoint safely and try another potentially taller left boundary, while retaining the current taller right boundary.
- If the right bar is shorter, reverse the argument: move `right--`. If equal, either endpoint can be discarded.

```text
Index:       0    1    2    3
Heights:     4    8    1    7
             L              R

Current (0,3): area = (3-0) * min(4,7) = 12

If we keep L=0 and move R inward:
  Every narrower candidate has width <= 2 and limiting height <= 4.
  Its area is therefore <= 8: cannot beat 12.

So we "might as well" discard L=0 and try L=1:
  Pair (1,3): width 2, min(8,7)=7 => area 14.
```

**Proof versus intuition:** The phrase "might as well keep the taller bar" is the memorable summary. The **reason the choice is safe** is that a shorter fixed endpoint, coupled with shrinking width, cannot yield a better area than the pair already inspected. This is an elimination argument, not a claim that moving the shorter pointer will necessarily improve the answer on the next step.

**Attribution:** The O(n) shorter-pointer rule was **explicitly supplied in the December 27 first attempt**. On December 29 I asked for the proof again and articulated this "might as well" reasoning to reinforce it. That follow-up is conceptual study, **not an independent spaced Java solve**.

### Diagram: why the shorter endpoint can be discarded

```text
              index     0   1   2   3   4
              height   [2,  5,  3,  4,  6]
                        L               R

Current candidate: width = 4, min height = 2, area = 8.

Keep L=0, move R left:
  L=0, R=3: area = 3 * min(2,4) = 6
  L=0, R=2: area = 2 * min(2,3) = 4
  L=0, R=1: area = 1 * min(2,5) = 2

All are <= 8 because their widths shrink and height stays <= 2.
So discard L=0. Moving L to 1 with R=4 allows:
  L=1, R=4: area = 3 * min(5,6) = 15.
```

This is an **elimination proof**, not an instruction to greedily select the tallest adjacent line. When `height[left] < height[right]`, every unexamined pair using that left endpoint and a narrower right endpoint is no better than the already evaluated area. Thus we can safely remove `left`. The symmetric argument applies when right is shorter.

If heights are equal, **either endpoint is safe to discard**. The 2026 implementation moves only `right` when equal.

## 4. Actual first Java submission and its two mistakes

I independently wrote the Java two-pointer loop **after the algorithm was revealed**. The initial submission was:

```java
while (left < right) {
    int maxHere = Math.min(a[left], a[right]) * (right-left+1);
    max = Math.max(max, maxHere);

    if (left < right) {
        left++;
    } else {
        right--;
    }
}
```

### Mistake A: off-by-one in width

I used `right-left+1`, which counts array positions, not the horizontal distance between lines.

```diff
- int maxHere = Math.min(a[left], a[right]) * (right-left+1);
+ int maxHere = Math.min(a[left], a[right]) * (right-left);
```

For adjacent indices 0 and 1, the width is 1, not 2.

### Mistake B: pointer condition repeated the loop condition

I used `if (left < right)` inside `while (left < right)`. This condition is **always true** during the loop, so my first draft only advanced `left`; it did not actually compare boundary heights.

```diff
- if (left < right) {
+ if (a[left] < a[right]) {
      left++;
  } else {
      right--;
  }
```

This fix was supplied during code review and then applied by me. Equal heights go to the `else` branch and move `right`, which is valid.

### Counterexample from my own `main`

```text
Input: [5,10,1]
        0  1 2

Initial code: 3 (wrong)
  First pair (0,2): min(5,1)*(2-0+1) = 3
  Then the loop moves left to 1 and gets 2.

Correct maximum: 5
  Pair (0,1): min(5,10)*(1-0) = 5.
```

This example reveals both the off-by-one and the incorrect movement rule. **The value 3 describes the reviewed first draft, not a recorded execution of Java.**

## 5. Final submitted Java, verified on GitHub

**Full source:** [`Solution_2026.java`](Solution_2026.java). The pushed implementation is correct and uses the two-pointer movement we have explained; no full Java method is repeated in Markdown.

The only necessary edits to the original draft were:

- Correct the width from `right-left+1` to **`right-left`**.
- Compare endpoint **heights**, not pointer indices, to decide which side advances. When the left endpoint is shorter, use `left++`; otherwise use `right--` (including ties).

**Time:** O(n) because each iteration advances one pointer inward, with at most n-1 iterations.  
**Auxiliary space:** O(1). The input array is not modified.

A taller bar may still yield less area if width shrinks too much. Advancing the shorter side only discards possibilities already proven unable to beat the current evaluated pair.

## 6. Suggested regression checks (not claimed to have been run)

| Input | Expected | Purpose |
| --- | ---: | --- |
| `[5,10,1]` | 5 | My first-draft counterexample |
| `[1,8,6,2,5,4,8,3,7]` | 49 | Standard larger example |
| `[1,1]` | 1 | Adjacent lines, equal heights |
| `[4,3,2,1,4]` | 16 | Outer equal-height optimum |
| `[2,5,3,4,6]` | 15 | Diagram used in guidance |
| `[2,5,3,4,1]` | 8 | Optimum excludes rightmost |
| `[2,10,1,2]` | 6 | Equal outer heights; no loss discarding either endpoint |
| `[0,0]` | 0 | Zero heights |

The user reported **"No build run"** for commit `9d603c2`. These test results are mathematically expected values and **not evidence that the final Java class was executed**.

## 7. Comparison with the preserved 2017 archive (only after 2026 submission)

The 2017 code was inspected **after** I submitted the corrected Java.

- [`ContainerWithMostWater_LC11_n2_TLE.java`](ContainerWithMostWater_LC11_n2_TLE.java) is the straightforward nested-loop O(n²) solution. This matches the brute-force method I independently described at the beginning of the 2026 attempt.
- [`ContainerWithMostWater_LC11.java`](ContainerWithMostWater_LC11.java) implements the O(n) inward two-pointer scan. It discards the shorter boundary and **advances both pointers on a tie**. It also contains my old explanatory comment about `[2,10,1,2]`.
- [`Practice.java`](Practice.java) likewise moves both pointers if the endpoint heights are equal, otherwise advances the shorter endpoint.
- **Difference in the 2026 version:** When endpoints tie, the new implementation moves only `right`, not both. **Both are correct:** with equal endpoint heights, any narrower pair involving either discarded endpoint cannot exceed the area already measured. Moving both can skip an extra iteration, but is not required for O(n) complexity.

**Retention honesty:** Having written the same optimization in 2017 does not mean I independently recalled it in 2026. In this session I recalled the brute-force geometry but required the shorter-side rule to be explained.

## 8. Two-track spaced-review plan (updated December 29)

**Current mastery:** December 27 first implementation is correct **after algorithm and code-review hints**. December 29 was a conceptual follow-up on pointer movement, **not** an independent delayed Java coding revision. The explicit "might as well keep the taller boundary" insight is a memory aid for the elimination proof, not evidence of cold coding mastery. Duration of today's follow-up was not measured.

**Mode A - coding revision #2: pending.** At least 24 full hours after the actual December 27 coding attempt (already eligible), preferably after a further delay from December 29's explanation. On a future day present **only the problem and fresh examples** without the prior solution or hints. Track time, any hint dependence, the exact width, tie handling, and whether the shorter-pointer rule is independently derived in both reasoning and Java.

**Mode B - deliberate Markdown review:** Use a separate active study session for the diagram, the two actual initial Java errors, and the explanation of why narrowing width rules out the shorter fixed boundary. Record the date **when a dedicated review actually occurs**; editing this document or asking one follow-up question must not be counted as a complete coding revision.

**Fresh-example policy:** Do not reuse the familiar arrays above as the leading examples on a cold revision. Retain historical examples in this file to preserve what actually happened, but use unseen inputs for future tests.
