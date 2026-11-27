# Console effects

A small Maven/Scala 2.13 example with three modules:

- `console`: `Console[F[_]]`, a generic hello program, and implementations using Cats Effect 3 kernel `Sync` and `Async`. The async version uses `cede` before delaying the print; console output itself is still synchronous.
- `console-monix`: a native Monix `Task` implementation plus an experimental Cats Effect 3 `Async[Task]` adapter used by the shared `Sync` and `Async` examples.
- `console-zio`: a native ZIO `Task` implementation and main. ZIO's Cats Effect 3 interop supplies the instances used by the `Sync` and `Async` examples.

Build and run (Maven and a JDK required):

```sh
mvn install
mvn -f console-monix/pom.xml exec:java -Dexec.mainClass=example.MonixMain
mvn -f console-zio/pom.xml exec:java -Dexec.mainClass=example.ZioMain
```

Inspect the Monix dependency graph with:

```sh
mvn -f console-monix/pom.xml dependency:tree -Dincludes=org.typelevel:cats-effect_2.13,org.typelevel:cats-effect-kernel_2.13
```

The Monix adapter is an **unsafe demo, not production code**. Only the methods needed by this example (`pure`, `flatMap`, `delay`/`suspend(Delay)`, and `cede`, plus basic error operations) are usable. Blocking and interruptible suspension, cancellation, fibers, concurrency, resource safety, and other unsupported operations deliberately throw `NotImplementedError`; do not rely on CE3 laws or guarantees. The test suite verifies the shared sync/async console effects run and that an unsupported cancellation operation fails explicitly.

The Monix example runs with Cats Effect 2's `cats-effect` and Cats Effect 3's `cats-effect-kernel` on its classpath. This example does not establish that the full Cats Effect 2 and 3 distributions can coexist in one application: both use the `cats-effect_2.13` Maven artifact, so Maven selects only one version.
