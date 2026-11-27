package example

import monix.eval.Task
import monix.execution.Scheduler.Implicits.global
import MonixAsync.asyncTask
import org.junit.Assert.assertEquals
import org.junit.Test

class MonixAsyncTest {
  @Test
  def runsSharedSyncAndAsyncConsolePrograms(): Unit = {
    val sync = Console.sync[Task].printLine("Monix CE3 Sync demo")
    val async = Console.async[Task].printLine("Monix CE3 Async demo")

    sync.runSyncUnsafe()
    async.runSyncUnsafe()
    assertEquals(42, MonixAsync.asyncTask.pure(42).runSyncUnsafe())
  }

  @Test(expected = classOf[NotImplementedError])
  def blockingFailsExplicitly(): Unit = {
    MonixAsync.asyncTask.blocking(())
  }

  @Test
  def unsupportedOperationsFailExplicitly(): Unit = {
    try {
      MonixAsync.asyncTask.uncancelable(_ => Task.now(()))
      throw new AssertionError("uncancelable should be an explicit stub")
    } catch {
      case _: NotImplementedError => ()
    }
  }
}
