// https://www.youtube.com/watch?v=S2YwlkAyP2U&list=PLmtsMNDRU0BwsVUbhsH2HMqDMPNhQ0HPc&index=3
package blog

object Traits {

  trait Talker(subject: String) {
    def talkTo(another: Talker): String
  }

  class Person(name: String) extends Talker("rock music") {
    override def talkTo(another: Talker): String = ""
  }

  class RockFan extends Talker("rock music") {
    override def talkTo(another: Talker): String = ""
  }
  //class RockFanatic extends RockFan with Talker("heavy metal")  // <- SYNTAX ERROR
  class RockFanatic extends RockFan with Talker  // <- no constructor argument in the 2nd mixin

  // derived traits will NOT pass constructor arguments to parent traits
  trait BrokenRecord extends Talker

  class AnnoyingFriend extends BrokenRecord with Talker("politics") {
    override def talkTo(another: Talker): String = ???
  }

  // super trait Paintable // error
  trait Paintable // error
  trait Color
  case object Red extends Color with Paintable
  case object Green extends Color with Paintable
  case object Blue extends Color with Paintable

  // in Scala 2 the inferred type of color will be Color with Product with Serializable
  // val color: Color with Product with Serializable = if (43 > 2) Red else Blue
  // it infers type Color
  val color: Color = if (43 > 2) Red else Blue

  /*
    scala.Product
    java.lang.Comparable
    java.lang.Serializable
   */
  def main(args: Array[String]): Unit =
    println("Traits Tutorial!")
}
