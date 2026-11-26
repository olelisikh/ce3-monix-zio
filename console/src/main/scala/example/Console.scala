package example

import cats.effect.kernel.{Async, Sync}

trait Console[F[_]] {
  def printLine(line: String): F[Unit]
}

object Console {
  def apply[F[_]](implicit console: Console[F]): Console[F] = console

  // Delay the effect of writing until F is evaluated.
  def sync[F[_]: Sync]: Console[F] = new Console[F] {
    def printLine(line: String): F[Unit] = Sync[F].delay(println(line))
  }

  // An asynchronous boundary before writing, useful when using Async capabilities.
  def async[F[_]: Async]: Console[F] = new Console[F] {
    def printLine(line: String): F[Unit] =
      Async[F].flatMap(Async[F].cede)(_ => Async[F].delay(println(line)))
  }

  def hello[F[_]: Console]: F[Unit] = Console[F].printLine("Hello, world!")
}
