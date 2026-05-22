// https://www.youtube.com/watch?v=QnrXubpILu4&list=PLmtsMNDRU0BwsVUbhsH2HMqDMPNhQ0HPc&index=2
package blog

object Enums {

  enum Permissions {
    case READ, WRITE, EXEC, NONE
  }

  /*
    In Scala an enum is implemented as a sealed class with the following constants
    + READ, WRITE, EXEC, NONE
   */
  val read: Permissions = Permissions.READ

  enum PermissionsWithBits(val bits: Int) {
    case READ extends PermissionsWithBits(4)  // 100
    case WRITE extends PermissionsWithBits(2) // 010
    case EXEC extends PermissionsWithBits(1)  // 001
    case NONE extends PermissionsWithBits(0)  // 000

    def toHex: String = Integer.toHexString(bits)
  }

  object PermissionsWithBits {
    def fromBits(bits: Int): PermissionsWithBits = // do bit checking
      PermissionsWithBits.NONE
  }

  val read2: PermissionsWithBits = PermissionsWithBits.READ
  val bitstring: Int = read2.bits
  val hexString: String = read2.toHex

  // standard API
  val first: Int = Permissions.READ.ordinal
  val allPermissions: Array[Permissions] = Permissions.values // array with all possible values
  val readPermissions: Permissions = Permissions.valueOf("READ")           // Permissions.READ

  def main(args: Array[String]): Unit =
    println("Enums Tutorial!")
    allPermissions.foreach(println)

}
