// https://www.youtube.com/watch?v=b1C8ybLpzUc&list=PLmtsMNDRU0BwsVUbhsH2HMqDMPNhQ0HPc&index=5

package blog

object TypedLambdas {

  /*
    - kinds = types of types
    - Int, String = value-level kind (level-0) => attach to values
    - List, Option = level-1 kind ("generics")
    - Functor, Monad = level-2 kind ("generics of generics")
  */
  val aNumber: Int = 42                   // Level 1
  val aList: List[Int] = List(42,43,44)   // Level 2

  class Functor[F[_]]
  val functorOption = new Functor[Option]

  // NOTE:
  // Generic types could be thought of as functions that
  // take type arguments and return higher-kinded types.

  // List is similar to a function = type constructor
  type MyList = [T] =>> List[T]   // MyList is equivalent to List

  type MapWithStringKey = [T] =>> Map[String, T]
  val addressBook: MapWithStringKey[String] = Map()
  // this is equivalent to...
  type MapWithStringKey2[T] = Map[String, T]  // exactly the same

  type SpecialEither = [T,E] =>> Either[E, Option[T]]
  // SpecialEither[Int, String] is equivalent to Either[String, Option[Int]]
  val specialEither: SpecialEither[Int, String] = Right(Some(2))

  // HOW TO USE TYPE LAMBDAS
  // monads
  trait Monad[M[_]] {
    def pure[A](value: A): M[A]
    def flatMap[A, B](ma: M[A])(transformation: A => M[B]) : M[B]
  }

  // monad for either
  // class EitherMonad[E] extends Monad[Either[E,?]] {} // This is not valid Scala
  // this should work for all possible definitions of Either
  // Either[String, Int], Either[String, String], Either[String, Person]

  // you can achieve the above with Type Lambdas
  class EitherMonad[E] extends Monad[[T] =>> Either[E,T]] {
    override def pure[A](value: A) = ???
    override def flatMap[A, B](ma: Either[E, A])(transformation: A => Either[E, B]) = ???
  }

  def main(args: Array[String]): Unit = {
    println("Hello world!")
  }
}
