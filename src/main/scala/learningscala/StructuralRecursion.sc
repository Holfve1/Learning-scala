sealed trait Food
final case object Antelope extends Food
final case object TigerFood extends Food
final case object Licorice extends Food
final case class CatFood(food: String) extends Food

// three ways of doing thr next bit
//1. polymorphism;
//2. patern matching in the base trait; and
//3. patern matching in an external object (as in the Diner example above).

//1

sealed trait Feline {
  def dinner: Food
}
final case class Lion() extends Feline {
  def dinner: Food = Antelope
}
final case class Tiger() extends Feline {
  def dinner: Food = TigerFood
}
final case class Panther() extends Feline {
  def dinner: Food = Licorice
}
def case class Cat(favouriteFood: String) extends Feline {
  def dinner: Food = CatFood(favouriteFood)
}

// 2
sealed trait Feline {
  def dinner: Food =
    this match {
      case Lion() => Antelope
      case Tiger() => TigerFood
      case Panther() => Licorice
      case Cat(favouriteFood) => CatFood(favouriteFood)
    }
}

// 3

object Diner {
  def dinner(feline: Feline): Food =
    feline match {
      case Lion() => Antelope
      case Tiger() => TigerFood
      case Panther() => Licorice
      case Cat(favouriteFood) => CatFood(favouriteFood)
    }
}


//-------------------------------------------

sealed trait TrafficLight {
  def next: TrafficLight
}
final case object Red extends TrafficLight {
  def next: TrafficLight = Green
}
final case object Green extends TrafficLight {
  def next: TrafficLight = Yellow
}
final case object Yellow extends TrafficLight {
  def next: TrafficLight = Red
}

//----------------

sealed trait TrafficLight {
  def next: TrafficLight =
    this match {
      case Red => Green
      case Green => Yellow
      case Yellow => Red
    }
}
final case object Red extends TrafficLight
final case object Green extends TrafficLight
final case object Yellow extends TrafficLight

//------------------------------------------------

sealed trait Calculation
final case class Success(result: Int) extends Calculation
final case class Failure(reason: String) extends Calculation

object Calculator {
  def +(calc: Calculation, num: Int): Calculation = calc match {
    case Success(result) => Success(result + num)
    case Failure(reason) => Failure(reason)
  }
}

// Calculator.+(Success(1), 1)
//res0: Calculation = Success(2)


sealed trait IntList
final case object End extends IntList
final case class Pair(head: Int, tail: IntList) extends IntList

val example = Pair(1, Pair(2, Pair(3, End)))
assert(sum(example) == 6)
assert(sum(example.tail) == 5)
assert(sum(End) == 0)

def sum(list: IntList): Int =
  list match {
    case End => d
    case Pair(hd, tl) =>
  }















