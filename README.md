# cos

A Java problem-solving collection using Maven and JUnit 5.

## Review progress

Open the [editable review table](https://github.com/users/pepperboy123456-beep/projects/1/views/1)
to track fresh practice across all 303 problem/exercise groups, including 217
distinct LeetCode problems. Sign in as the project owner to edit Status, Last
reviewed, Next review, and Notes directly in the table. Changes save immediately;
no Markdown editing or commit is needed.

Use the Code link to open a problem folder, or open a row's title for all its
implementation links. Filter by Topic to focus on one area. The project is
public to read; editing requires write access.

All entries start Unreviewed; adding a solution does not count as reviewing it.

For interview-prep learning logs, follow [DSA_SESSION_START.md](DSA_SESSION_START.md):
keep full implementations in `.java` files, **never duplicate full methods/classes
in Markdown notes**; link to Java and use only minimal mistake-specific snippets
or diffs.
Review dates are manual, not automatic reminders. The [tracker guide and linked
problem directory](TRACKER.md) explain the statuses. Progress lives only in the
GitHub Project, not in a second Markdown status table.

## Problem collection

Start with the [problem catalog](PROBLEMS.md) to browse 867 imported Java files
and local exercises, organized by topic. The source folders live
directly under `src/main/java`: `arrays`, `binarytree`, `graphs`,
`dynamicprogramming`, `strings`, `matrix`, and other topics, without legacy
`gos`, `AAT`, or `ZTODO` subdivisions.

Each problem keeps its implementations together, with revision/variant
subfolders where needed. Colliding legacy copies are retained as separate
attempts, not overwritten or silently deduplicated. Shared helper imports and
package declarations match the new locations.

The [migration manifest](migration.csv) records each imported file's original and new path,
package, legacy group, entry-point marker, and source checksum. Original
comments and attribution remain in the sources. The former `ZTODO` designation
is recorded as provenance, not as a correctness assessment. Videos, images,
compiled files, old Git history, and Eclipse metadata are not imported.

Some legacy solutions are incomplete or intentionally incorrect; successful
compilation does not establish algorithm correctness. Existing sample inputs
and algorithms have not been rewritten. Language examples use `javalanguage`
instead of the JVM-reserved `java.*` namespace.

## Run in VS Code

With Extension Pack for Java installed, open a Java file with a `main` method
and click the **Run Java** play button at the top-right of the code editor.
Only that entry point runs, and its output appears in the **Terminal** panel.
The catalog marks runnable files with `(main)`; helper classes and notes do
not have their own entry point.

To debug, click beside a line number to set a breakpoint, then use the play
button's dropdown and choose **Debug Java**. While paused, open **Run and
Debug > Variables > Local** to inspect variables, or add expressions under
**Watch**. Use **F10** to step over and **F5** to continue.

Alternatively, select **Run Current File** in **Run and Debug** and click
the green play button. The **GcdLcm** configuration launches the local
[GCD/LCM exercise](src/main/java/math/gcdlcm/GcdLcm.java).

### Adding a problem

For a new problem, create a folder under the appropriate topic in
`src/main/java`, use a matching lowercase package, and give each independently
runnable class its own `main`. For example, save this as
`src/main/java/arrays/myproblem/MyProgram.java`:

```java
package arrays.myproblem;

public class MyProgram {
    public static void main(String[] args) {
        System.out.println("My program");
    }
}
```

The **Run Java** button and **Run Current File** also work for new classes
without adding another launch configuration. Add the new problem to the
[catalog](PROBLEMS.md) and [linked problem directory](TRACKER.md). In the
[review table](https://github.com/users/pepperboy123456-beep/projects/1/views/1),
add a draft item with its implementation links, set Topic and Code, and start
its Status as Unreviewed. Leave review dates blank until you practice it.
The packaged JAR and `run.ps1` run `math.gcdlcm.GcdLcm` by default.

## Run with the installed local tools

The project-local JDK and Maven are in `.tools` and do not modify system settings.
From this folder, build, test, and run:

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File .\run.ps1
```

The script requires the local tools. The standalone commands below can instead
be used with your own Java and Maven installations.

## Requirements

- JDK 17 or newer
- Maven 3.6.3 or newer

## Build and test

From this folder:

```powershell
mvn clean verify
```

## Run

After building:

```powershell
java -jar target\cos-1.0-SNAPSHOT.jar
```

The default example prints the prime factors of 54 and 63, followed by
`GCD: 9` and `LCM: 378`. Edit the example's input numbers to try other values.

## Layout

- [PROBLEMS.md](PROBLEMS.md): topic/problem/implementation catalog
- [migration.csv](migration.csv): original-to-current source mapping and checksums
- `src/main/java/<topic>/`: imported problems and language examples
- `pom.xml`: build and dependencies
- [GcdLcm.java](src/main/java/math/gcdlcm/GcdLcm.java): default application entry point
- [GcdLcmTest.java](src/test/java/math/gcdlcm/GcdLcmTest.java): GCD/LCM example test
