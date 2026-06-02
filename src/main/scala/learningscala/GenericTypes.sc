// normal example outcomes are limited by their type
sealed trait Calculation
final case class Success(result: Double) extends Calculation
final case class Failure(reason: String) extends Calculation

// this is generic typing - outcome no longer tied to type
sealed trait Result[A]
case class Success[A](result: A) extends Result[A]
case class Failure[A](reason: String) extends Result[A]
//even if the class itself doesn't need it, it needs to be input to extend it to the extended trait
// eg above, Failure doesn't use it but Result needs it

//===================================================================================

sealed trait IntList
final case object End extends IntList
final case class Pair(head: Int, tail: IntList) extends IntList

//===================================================================================

sealed trait LinkedList[A] {
  def length: Int =
    this match {
      case Pair(hd, tl) => 1 + tl.length
      case End() => 0
    }
  def contains(item: A): Boolean =
    this match {
      case Pair(hd, tl) =>
        if(hd == item)
          true
        else
          tl.contains(item)
      case End() => false
    }
}
final case class Pair[A](head: A, tail: LinkedList[A]) extends LinkedList[A]
final case class End[A]() extends LinkedList[A]

//===================================================================================

sealed trait Result[A]
case class Success[A](result: A) extends Result[A]
case class Failure[A](reason: String) extends Result[A]

//===================================================================================

sealed trait LinkedList[A] {
  def apply(index: Int): Result[A] =
    this match {
      case Pair(hd, tl) =>
        if(index == 0)
          Success(hd)
        else
          tl(index - 1)
      case End() =>
        Failure("Index out of bounds")
    }
final case class Pair[A](head: A, tail: LinkedList[A]) extends LinkedList[A]
final case class End[A]() extends LinkedList[A]

//===================================================================================

sealed trait IntList {
  def fold(baseCount: Int, f: (Int, Int) => : Int =
    this match {
      case End => baseCount
      case Pair(hd, tl) => f(hd, tl.fold(baseCount, f))
    }
  def length: Int =
    fold(0, (_, tl) => 1 + tl)
  def product: Int =
    fold(1, (hd, tl) => hd * tl)
  def sum: Int =
    fold(0, (hd, tl) => hd + tl)
}

final case object End extends IntList
final case class Pair(head: Int, tail: IntList) extends IntList

//===================================================================================

  // if we wanted to include double as the out come changes we needed to make it a generic type
sealed trait IntList {
  def fold[A](end: A, f: (Int, A) => A): A =
    this match {
      case End => end
      case Pair(hd, tl) => f(hd, tl.fold(end, f))
    }
  def length: Int =
    fold[Int](0, (_, tl) => 1 + tl)
  def product: Int =
    fold[Int](1, (hd, tl) => hd * tl)
  def sum: Int =
    fold[Int](0, (hd, tl) => hd + tl)
  def double: IntList =
    fold[IntList](End, (hd, tl) => Pair(hd * 2, tl))
}
final case object End extends IntList
final case class Pair(head: Int, tail: IntList) extends IntList

//===================================================================================

//generic folds for generic data

def fold[B](end: B, pair: (A, B) => B): B =
  this match {
    case End() => end
    case Pair(hd, tl) => pair(hd, tl.fold(end, pair))
  }

//===================================================================================
case class Pair[A, B](one: A, two: B)
  // the in._1 returns the first input if it was in._2 it would return the second
def tuplized[A, B](in: (A, B)) = in._1
  //===============
  (1, "a") match {
    case (a, b) => a + b
  }
// res: String = 1a
//===============

sealed trait Sum[A, B] {
  def fold[C](left: A => C, right: B => C): C =
    this match {
      case Left(a) => left(a)
      case Right(b) => right(b)
    }
}
final case class Left[A, B](value: A) extends Sum[A, B]
final case class Right[A, B](value: B) extends Sum[A, B]

  //===============

sealed trait Maybe[A] {
  def fold[B](full: A => B, empty: B): B =
    this match {
      case Full(v) => full(v)
      case Empty() => empty
  }
}
final case class Full[A](value: A) extends Maybe[A]
final case class Empty[A]() extends Maybe[A]

//===============




