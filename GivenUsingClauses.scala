// https://www.youtube.com/watch?v=vpL-JPHt9qw&list=PLmtsMNDRU0BwsVUbhsH2HMqDMPNhQ0HPc&index=7

package blog

// census
case class Person(surname: String, name: String, age: Int)

object GivenUsingClauses {

  // use everywhere
  val personOrdering: Ordering[Person] = new Ordering[Person] {
    override def compare(x: Person, y: Person): Int =
      x.surname.compareTo(y.surname)
  }

  def listPeople(person : Seq[Person])(ordering: Ordering[Person]) : Seq[Person] = ???
  def someOtherMethodRequiringOrdering(alice: Person, bob: Person)(ordering: Ordering[Person]): Int = ???

  // find the "standard" value
  // explicitly call methods

  // given/using clauses
  //given standardPersonOrdering as Ordering[Person] // THIS DOES NOT COMPILE use ":" instead of "as"
//  given standardPersonOrdering : Ordering[Person] {
//    override def compare(x: Person, y: Person): Int =
//      x.surname.compareTo(y.surname)
//  }

  def someMethodRequiringStandardPersonOrdering(person : List[Person])(using ordering: Ordering[Person]): List[Person] = ???

  // import givens
  // 1 - import explicitly
  import StandardValues.standardPersonOrdering

  // 2 - import given for a TYPE (the only one)
  import StandardValues.{given Ordering[Person]}
  someMethodRequiringStandardPersonOrdering(List(Person("Weasley", "Ron", 15), Person("Potter", "Harry", 15)))  // <-- given is injected here

  // 3 - import all givens
  // import StandardValues.{given _}
  import StandardValues.given

  import StandardValues._ // does NOT import givens
  // Note that "import StandardValues._" // does NOT import all the givens

  // why? much cleaner code

  // deriving givens
  // working with options
  // create a given Ordering[Option[T]] if we had an Ordering[T] in scope

  //given optionOrdering[T](using normalOrdering: Ordering[T]) as Ordering[Option[T]]
  given optionOrdering[T](using normalOrdering: Ordering[T]) : Ordering[Option[T]] with {
    def compare(x: Option[T], y: Option[T]): Int = (x,y) match {
      case (None, None) => 0
      case (None, _) => -1
      case (_, None) => 1
      case (Some(a), Some(b)) => normalOrdering.compare(a,b)
    }
  }
}

object StandardValues {
  given standardPersonOrdering: Ordering[Person] {
    override def compare(x: Person, y: Person): Int =
      x.surname.compareTo(y.surname)
  }
}

//def main(args: Array[String]): Unit = {}
