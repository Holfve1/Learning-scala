package learningscala

object Lesson1 {
  def name: String = "Probably the best object ever"
}
//Lesson1.name
// returns "Probably the best object ever"

object Lesson2 {
  def hello(name: String) =
    "Hello " + name
}
//Lesson2.hello("Chris")
//returns "Hello Chris"

object Lesson3 {
  val name = "Chris"
  def hello(other: String): String =
    name + " Says Hello to " + other
}
//
//Lesson3.hello("Sam")
//returns "Sam says Hello to Chris"

object Oswald {
  val colour: String = "Black"
  val food: String = "Milk"
}

object Henderson {
  val colour: String = "Ginger"
  val food: String = "Chips"
}

object Quintin {
  val colour: String = "Tabby and White"
  val food: String = "Curry"
}

object calc {
  def square(x: Double): Double = x * x
  def cube(x: Double): Double = x * square(x)

  def square(x: Int): Int = x * x
  def cube(x: Int): Int = x * square(x)
}

object person {
  val firstName: String = "Chris"
  val lastName: String = "Holfve"
}

object alien {
  def greet(p: person.type): String =
    "Greetings, " + p.firstName + " " + p.lastName
}

// alien.greet(person)
// val res52: String = "Greetings, Chris Holfve"


object clock {
  def time = System.currentTimeMillis
}