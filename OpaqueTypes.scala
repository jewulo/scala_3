// https://www.youtube.com/watch?v=8-b2AoctkiY&list=PLmtsMNDRU0BwsVUbhsH2HMqDMPNhQ0HPc&index=4
package blog

object OpaqueTypes {

//  case class Name(value: String) {
//    // additional logic
//  }

  object SocialNetwork {  // "domain"
    opaque type Name = String // type Name cannot be used outside this object scope because it is opaque

    // 1 - companion object
    object Name {
      def fromString(s: String): Option[Name] =
        if (s.isEmpty || s.charAt(0).isLower) None else Some(s) // simplified
    }

    // 2 - extension methods
    extension (n: Name) {
      // defining length on the Name type
      def length: Int = n.length  // calling length on the String class
    }
  }

  import SocialNetwork._

  // outside the scope, Name != String
  // val name: Name = "Daniel" // will not compile

  object Graphics {
    opaque type Color = Int   // in hex
    opaque type ColorFilter <: Color = Int  // subtype of Color defined as Int

    val Red: Color = 0xFF000000
    val Green: Color = 0x00FF0000
    val Blue: Color = 0x0000FF00
    val halfTransparency: ColorFilter = 0x88  // 50% transparency
  }

  import Graphics._
  case class OverlayFilter(c: Color)

  val fadeLayer = OverlayFilter(halfTransparency) // ColorFilter "extends" Color

  def main(args: Array[String]): Unit = {
    println("Opaque Types Tutorial!")

    val nameOption = Name.fromString("Daniel")  // Some("Daniel")
    nameOption.foreach(println)
    //nameOption.map(_.charAt(0)) // charAt is not defined for type Name

    // we can use method length because we have an extension defined above
    val danielsNameLengthOption = nameOption.map(_.length)
    danielsNameLengthOption.foreach(println)
  }
}
