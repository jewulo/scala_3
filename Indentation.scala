// https://www.youtube.com/watch?v=xWCb54turxg&list=PLmtsMNDRU0BwsVUbhsH2HMqDMPNhQ0HPc&index=6
package blog

import scala.concurrent.Future

object Indentation {

  // if-expressions

  // one-liner
  val aCondition1 = if (2 > 3) "bigger" else "smaller"

  // java-style
  val aCondition2 =
    if (2 > 3) {
      "bigger"
    } else {
      "smaller"
    }

  // compact
  val aCondition3 =
    if (2 > 3) "bigger"
    else "smaller"

  // this does not work for me.
//  val aCondition4 =
//    if 2 > 3
//      "bigger"
//    else
//      "smaller"

  // but this does works.
    val aCondition4 =
      if 2 > 3 then
        "bigger"
      else
        "smaller"

  // scala 3 one-liner
  val aCondition5 = if 2 > 3 then "bigger" else "smaller"

  // scala 3 compact
  val aCondition6 =
    if 2 > 3 then "bigger"
    else "smaller"

  // for comprehensions with braces
  for {
    n <- List(1,2,3)
    c <- List("a","b","c")
  } yield s"$c$n"

  // for comprehensions without braces, for on yield as to be on same indent
  for
    n <- List(1,2,3)
    c <- List("a","b","c")
  yield s"$c$n"

  // indentation regions
  // methods without braces
  def computeMeaningOfLife(year: Int): Int =  // indentation
    println("Computing")



    42

  // best to uses braces for visibility and clarity
  def computeMeaningOfLife2(year: Int): Int = { // indentation
    println("Computing")


    42
  }

  class Animal: // the colon introduces an indentation region
    def ear(): Unit = ???

  // classes, traits, objects, enums

  // THIS DOES NOT WORK
  //given myOrder as Ordering[Int]:
  //  def compare(x: Int, y: Int) = x - y

  import scala.concurrent.ExecutionContext.Implicits.global
  val aFuture = Future {
    42
  }

  // using indentation instead of braces
  val aFuture2 = Future:
    println("hello future")
    42

  val aProcessedList = List(1,2,3).map {x =>
    println(s"processing $x")
    x + 1
  }
  // or using indentation regions
  val aProcessedList2 = List(1,2,3).map:
    x =>
      println(s"processing $x")
      x + 1

  // end tokens for indentation region
  class Animal2: // the colon introduces an indentation region
    def eat(): Unit =
      println("Eating")
    end eat
  end Animal2

  def main(args: Array[String]): Unit = {
    println("Hello world!")
    println(computeMeaningOfLife(2020))
    println(computeMeaningOfLife2(2020))
    println(aProcessedList)
    println(aProcessedList2)
  }
}
