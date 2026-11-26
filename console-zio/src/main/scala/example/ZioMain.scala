package example

import zio.{Task, ZIOAppDefault}
import zio.interop.catz._

object ZioMain extends ZIOAppDefault {
  implicit val console: Console[Task] = new Console[Task] {
    def printLine(line: String): Task[Unit] = zio.Console.printLine(line)
  }

  def run: Task[Unit] =
    for {
      _ <- Console.hello[Task]
      _ <- Console.sync[Task].printLine("Hello from Sync!")
      _ <- Console.async[Task].printLine("Hello from Async!")
    } yield ()
}
