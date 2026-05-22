// https://www.youtube.com/watch?v=orTmm6OMaLw&list=PLmtsMNDRU0BwsVUbhsH2HMqDMPNhQ0HPc&index=1
package blog

import blog.NewTypes.{Camera, HostController, PortConfig, PortController}

import java.io.File

object NewTypes
{
  // 1 - literal types
  val aNumber = 3
  val three: 3 = 3  // 3 <: Int implies that type 3 is a subtype of Int

  def passNumber(n: Int): Unit = println(n)
  passNumber(45)
  passNumber(three) // ok

  def passStrict(n: 3): Unit = println(n)
  passStrict(three)
  //passStrict(45)  // not ok

  val pi: 3.14 = 3.14
  val truth: true = true
  val myFavoriteLanguage: "Scala" = "Scala"

  def doSomethingWithYourLife(meaning: Option[42]): Unit = meaning.foreach(println)

  // 2 - union types
  def ambivalentMethod(arg: String | Int) = arg match {
    case _: String => println("a string: $arg")
    case _: Int => println("a int: $arg")
  }

  ambivalentMethod(42)
  ambivalentMethod("Scala")

  type Error[T] = T | "error"
  def handleResource(file: Error[File]): Unit = {
    ()
  }

  val stringOrInt: Any = if (43 > 0) "a string" else 43
  val aStringOrInt: String | Int = if (43 > 0) "a string" else 43

  // 3 - intersection types
  trait Camera {
    def use(): Unit = println("snap")
  }

  trait Phone {
    def use(): Unit = println("ring")
  }

  def useSmartDevice(sp: Camera & Phone): Unit = {
    sp.use()
  }

  class Smartphone extends Camera with Phone {
    override def use(): Unit = println("smart")
  }
  useSmartDevice(new Smartphone)  // OK

  trait HostConfig
  trait HostController {
    def get : Option[HostConfig]
  }

  trait PortConfig
  trait PortController {
    def get : Option[PortConfig]
  }

  // note that Option[HostConfig] & Option[PortConfig] <=> Option[HostConfig & PortConfig]
  def getConfigs(controller: HostController & PortController): Option[HostConfig] & Option[PortConfig] = controller.get

  def main(args: Array[String]): Unit =
    println("NewTypes Tutorial!")
}