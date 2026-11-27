package example

import monix.eval.Task
import monix.execution.Scheduler.Implicits.global
import MonixAsync.asyncTask
import scala.concurrent.Await
import scala.concurrent.duration.Duration

object MonixMain {
  implicit val console: Console[Task] = new Console[Task] {
    def printLine(line: String): Task[Unit] = Task.eval(println(line))
  }

  def main(args: Array[String]): Unit = {
    (for {
      _ <- Console.hello[Task]
      _ <- Console.async[Task].printLine("hello async")
      _ <- Console.sync[Task].printLine("hello sync")
    } yield ()).runSyncUnsafe()
  }
}
