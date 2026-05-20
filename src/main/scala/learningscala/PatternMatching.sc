//----------------------------------------
//Pattern Matching

//Feed the cats

case class Cat(colour: String, food: String)

val oswald = new Cat("Black","Milk")
val henderson = new Cat("Ginger","Chips")
val quentin = new Cat("Tabby and white", "Curry")
// _ underscores in this are used as any so it doesn't matter what the input is

object ChipShop {
  def willServe(cat: Cat): Boolean = cat match{
    case Cat(_, "Chips") => true
    case Cat(_, _) => false
  }
}

//----------------------------------------
//Get off my lawn!

case class Film(name: String, yearOfRelease: Int, imdbRating: Double, director: String)

object GetOffMyLawn {
  def movieCritic(film: Film): Double = film match{
    case Film(_, _, _, "eastwood") => 10.0
    case Film(_, _, _, "mcTiernan") => 7.0
    case Film(_, _, _, _) => 3.0
  }
}

val memento = new Film("Memento", 2000, 8.5, "nolan")
val darkKnight = new Film("Dark Knight", 2008, 9.0, "nolan")
val inception = new Film("Inception", 2010, 8.8, "nolan")
val highPlainsDrifter = new Film("High Plains Drifter", 1973, 7.7, "eastwood")
val outlawJoseyWales = new Film("The Outlaw Josey Wales", 1976, 7.9, "eastwood")
val unforgiven = new Film("Unforgiven", 1992, 8.3, "eastwood")
val granTorino = new Film("Gran Torino", 2008, 8.2, "eastwood")
val invictus = new Film("Invictus", 2009, 7.4, "eastwood")
val predator = new Film("Predator", 1987, 7.9, "mcTiernan")

//----------------------------------------
//Traits
trait Feline {
  def colour: String
  def sound: String
}

case class Cat(colour: String, food: String) extends Feline {
  val sound = "Meow"
}
case class Tiger(colour: String) extends Feline {
  val sound = "Roar"
}
case class Lion(colour: String, maneSize: Int) extends Feline {
  val sound = "Roar"
}
case class Panther(colour: String) extends Feline {
  val sound = "Roar"
}

//----------------------------------------

// adding the sealed before the trait means the trait can only be used in that file
// not in any others within the project - this only works for the trait not the classes see below

// the use of final in the classes does the same thing as sealed.
sealed trait Shape {
  def sides: Int
  def perimeter: Double
  def area: Double
}

final case class Circle(radius: Double) extends Shape {
  val sides = 1
  val perimeter = 2 * math.Pi * radius
  val area = math.Pi * radius * radius
}
final case class Rectangle(width: Double, height: Double) extends Shape {
  val sides = 4
  val perimeter = (width + height) * 2
  val area = width * height
}
final case class Square(height: Double) extends Shape {
  val sides = 4
  val perimeter = height * sides
  val area = height * height
}

//----------------------------------------

sealed trait Shape {
  def sides: Int
  def perimeter: Double
  def area: Double
}

sealed trait Colour {
  def red: Int
  def green: Int
  def blue: Int

  def isLight = (red + green + blue) < 3
  def isDark = !isLight
}

final case class Red() extends Colour {
  val red = 1
  val green = 0
  val blue = 0
}

final case class Brown() extends Colour {
  val red = 1
  val green = 1
  val blue = 0
}

final case class Purple() extends Colour {
  val red = 1
  val green = 0
  val blue = 2
}
final case class Circle(radius: Double, colour: Colour)extends Shape {
  val sides = 1
  val perimeter = 2 * math.Pi * radius
  val area = math.Pi * radius * radius
}

object Draw {
  def apply(shape: Shape, colour: Colour): String = shape match {
    case Circle(radius, colour) =>
      s"A ${Draw(colour)} circle of radius ${radius}cm"
  }
}

//--------------------------------------------------

//traits don't always need to be populated with anything - can be used to connect 2 objects/classes together
sealed trait DivisionResult
final case class Finite(value: Int) extends DivisionResult
final case object Infinite extends DivisionResult

object divide {
  def apply(num: Int, den: Int): DivisionResult =
    if(den == 0) Infinite else Finite(num / den)
}
//the below is a test
divide(1, 0) match {
  case Finite(value) => s"It's finite: ${value}"
  case Infinite => s"It's infinite"
}

//-----------------------------------------------

sealed trait TrafficLight
final case class Green extends TrafficLight
final case class Amber extends TrafficLight
final case class Red extends TrafficLight

//-----------------------------------------------

sealed trait Calculation
final case class success(result: Int) extends Calculation
final case class fail(reason: String) extends Calculation

//-----------------------------------------------

final case class BottledWater(size: Int, source: Source, carbonated: Boolean)
sealed trait Source
final case class Well extends Source
final case class Spring extends Source
final case class Tap extends Source





