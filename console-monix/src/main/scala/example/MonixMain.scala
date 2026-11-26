package example

import monix.eval.Task
import monix.execution.Scheduler.Implicits.global
import scala.concurrent.Await
import scala.concurrent.duration.Duration

object MonixMain {
  implicit val console: Console[Task] = new Console[Task] {
    def printLine(line: String): Task[Unit] = Task.eval(println(line))
  }

  def main(args: Array[String]): Unit =
    Await.result(Console.hello[Task].runToFuture, Duration.Inf)
}
