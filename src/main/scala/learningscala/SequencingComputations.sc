// ## Generics

// this way it can be any type although it has limitations... apparently
final case class Box[A](value: A)
// the [A] is called a type parameter
// if using this you should always use single upper case letters. A, B, G, M
// input output below
//scala> Box("Hi")
//val res0: Box[String] = Box("Hi")
//----------------------------------------------------------
// Generic Algebraic Data Types
sealed trait Result[A]
case class Success[A](result: A) extends Result[A]
case class Failure[A](reason: String) extends Result[A]
//----------------------------------------------------------
sealed trait IntList {
  def length: Int =
    this match {
      case End => 0
      case Pair(hd, tl) => 1 + tl.length
    }
  def double: IntList =
    this match {
      case End => End
      case Pair(hd, tl) => Pair(hd * 2, tl.double)
    }
  def product: Int =
    this match {
      case End => 1
      case Pair(hd, tl) => hd * tl.product
    }
  def sum: Int =
    this match {
      case End => 0
      case Pair(hd, tl) => hd + tl.sum
    }
}
final case object End extends IntList
final case class Pair(head: Int, tail: IntList) extends IntList


sealed trait linkedList[A] {
  def length: Int =
    this match {
      case End => 0
      case Pair(hd, tl) => 1 + tl.length
    }
  def contains(item: A): Boolean =
    this match {
      case Pair(hd, tl) =>
        if(hd == item)
          true
        else
         tl.contains(item)
      case End => false
    }
  def apply(n: Int): A = {
    this match {
      case Pair(hd, tl) =>
        if(n == 0)
          hd
        else
          tl.apply(n - 1)
      case End => throw new Exception("no more")
    }
  }
}
final case object End[A] extends linkedList[A]
final case class Pair[A](head: A, tail: linkedList[A]) extends linkedList[A]