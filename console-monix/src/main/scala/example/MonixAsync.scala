package example

import cats.effect.kernel.{Async, Poll, Sync}
import monix.eval.Task

import scala.concurrent.ExecutionContext
import scala.concurrent.duration.FiniteDuration

/**
  * Unsafe demonstration adapter only. This intentionally does not implement CE3's
  * cancellation, concurrency, or resource-safety semantics and must not be used in
  * production code.
  */
object MonixAsync {
  implicit val asyncTask: Async[Task] = new Async[Task] {
    private def unsupported[A](method: String): A =
      throw new NotImplementedError(s"MonixAsync.$method is not implemented (unsafe demo)")

    override def pure[A](value: A): Task[A] = Task.now(value)
    override def flatMap[A, B](fa: Task[A])(f: A => Task[B]): Task[B] = fa.flatMap(f)
    override def tailRecM[A, B](a: A)(f: A => Task[Either[A, B]]): Task[B] = unsupported("tailRecM")
    override def raiseError[A](error: Throwable): Task[A] = Task.raiseError(error)
    override def handleErrorWith[A](fa: Task[A])(f: Throwable => Task[A]): Task[A] = fa.onErrorHandleWith(f)
    override def delay[A](thunk: => A): Task[A] = Task.eval(thunk)
    override def suspend[A](hint: Sync.Type)(thunk: => A): Task[A] = hint match {
      case Sync.Type.Delay => Task.eval(thunk)
      case _ => unsupported(s"suspend($hint)")
    }
    override def cede: Task[Unit] = Task.shift

    override def evalOn[A](fa: Task[A], ec: ExecutionContext): Task[A] = unsupported("evalOn")
    override def executionContext: Task[ExecutionContext] = unsupported("executionContext")
    override def cont[K, R](cont: cats.effect.kernel.Cont[Task, K, R]): Task[R] = unsupported("cont")
    override def start[A](fa: Task[A]): Task[cats.effect.kernel.Fiber[Task, Throwable, A]] = unsupported("start")
    override def racePair[A, B](fa: Task[A], fb: Task[B]): Task[Either[(cats.effect.kernel.Outcome[Task, Throwable, A], cats.effect.kernel.Fiber[Task, Throwable, B]), (cats.effect.kernel.Fiber[Task, Throwable, A], cats.effect.kernel.Outcome[Task, Throwable, B])]] = unsupported("racePair")
    override def never[A]: Task[A] = unsupported("never")
    override def sleep(duration: FiniteDuration): Task[Unit] = unsupported("sleep")
    override def ref[A](a: A): Task[cats.effect.kernel.Ref[Task, A]] = unsupported("ref")
    override def deferred[A]: Task[cats.effect.kernel.Deferred[Task, A]] = unsupported("deferred")
    override def forceR[A, B](fa: Task[A])(fb: Task[B]): Task[B] = unsupported("forceR")
    override def uncancelable[A](body: Poll[Task] => Task[A]): Task[A] = unsupported("uncancelable")
    override def canceled: Task[Unit] = unsupported("canceled")
    override def onCancel[A](fa: Task[A], fin: Task[Unit]): Task[A] = unsupported("onCancel")
    override def monotonic: Task[FiniteDuration] = unsupported("monotonic")
    override def realTime: Task[FiniteDuration] = unsupported("realTime")
    override def unique: Task[cats.effect.kernel.Unique.Token] = unsupported("unique")
  }
}
