# cos

A Java problem-solving collection using Maven and JUnit 5.

## Problem collection

Start with the [problem catalog](PROBLEMS.md) to browse 867 imported Java files
in 301 problem/example groups, organized by topic. The source folders live
directly under `src/main/java`: `arrays`, `binarytree`, `graphs`,
`dynamicprogramming`, `strings`, `matrix`, and other topics, without legacy
`gos`, `AAT`, or `ZTODO` subdivisions.

Each problem keeps its implementations together, with revision/variant
subfolders where needed. Colliding legacy copies are retained as separate
attempts, not overwritten or silently deduplicated. Shared helper imports and
package declarations match the new locations.

The [migration manifest](migration.csv) records every original and new path,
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
the green play button. **Run App** launches the original greeting example.

### Multiple programs

Each class below has its own `public static void main(String[] args)`:

- [App.java](src/main/java/com/example/cos/App.java): greeting
- [NumbersExample.java](src/main/java/com/example/cos/NumbersExample.java): arithmetic
- [LoopsExample.java](src/main/java/com/example/cos/LoopsExample.java): squares from 1 to 5
- [ArraysExample.java](src/main/java/com/example/cos/ArraysExample.java): sorting and summing
- [StringsExample.java](src/main/java/com/example/cos/StringsExample.java): string operations

Open the Java file you want to run, select **Run Current File** in the
**Run and Debug** dropdown, and click the green play button. Keep that Java file
active when launching. Only its `main` runs; the other programs do not run.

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
without adding another launch configuration. Add the new problem to the catalog
so it remains easy to find.
The packaged JAR and `run.ps1` still run `App` by default.

## Run with the installed local tools

The project-local JDK and Maven are in `.tools` and do not modify system settings.
From this folder, build, test, and run:

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File .\run.ps1
powershell -NoProfile -ExecutionPolicy Bypass -File .\run.ps1 -Name Ada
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
java -jar target\cos-1.0-SNAPSHOT.jar Ada
```

The default output is `Hello, World!`. Passing a name prints a personalized greeting.

## Layout

- [PROBLEMS.md](PROBLEMS.md): topic/problem/implementation catalog
- [migration.csv](migration.csv): original-to-current source mapping and checksums
- `src/main/java/<topic>/`: imported problems and language examples
- `src/main/java/com/example/cos/`: existing examples and local exercises
- `pom.xml`: build and dependencies
- `src/main/java/com/example/cos/App.java`: application entry point
- `src/test/java/com/example/cos/AppTest.java`: greeting tests
