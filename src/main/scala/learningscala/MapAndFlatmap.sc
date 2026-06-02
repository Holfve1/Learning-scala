// this page will be mostly conceptual on how map and flatmap works

// functor Anything you can call map on.
//That's it. If it has a map that transforms the inside while keeping the wrapper — it's a functor.

//List(1,2,3).flatMap(x => List(x, x*2))  // List is a monad
//Option(5).flatMap(x => Some(x * 2))     // Option is a monad
//Either[String, Int]                      // Either is a monad

//in general you could just do it like the line below
List(1, 2, 3).map(_ * 2)  // List(2, 4, 6)

//=========================================================
//------map------
sealed trait LinkedList[A] {
  def map[B](fn: A => B): LinkedList[B] =
    this match {
      case Pair(hd, tl) => Pair(fn(hd), tl.map(fn))
      case End() => End[B]()
    }
}

//=========================================================

sealed trait Maybe[A] {
  def flatMap[B](fn: A => Maybe[B]): Maybe[B] =
    this match {
      case Full(v) => fn(v)
      case Empty() => Empty[B]()
    }
}
final case class Full[A](value: A) extends Maybe[A]
final case class Empty[A]() extends Maybe[A]

//=========================================================

sealed trait Maybe[A] {
  def flatMap[B](fn: A => Maybe[B]): Maybe[B] =
    this match {
      case Full(v) => fn(v)
      case Empty() => Empty[B]()
    }
  def map[B](fn: A => B): Maybe[B] =
    this match {
      case Full(v) => Full(fn(v))
      case Empty() => Empty[B]()
    }
}
final case class Full[A](value: A) extends Maybe[A]
final case class Empty[A]() extends Maybe[A]

//=========================================================

sealed trait Maybe[A] {
  def flatMap[B](fn: A => Maybe[B]): Maybe[B] =
    this match {
      case Full(v) => fn(v)
      case Empty() => Empty[B]()
    }
  def map[B](fn: A => B): Maybe[B] =
    flatMap[B](v => Full(fn(v)))
}
final case class Full[A](value: A) extends Maybe[A]
final case class Empty[A]() extends Maybe[A]

//=============================

val saidList= List(1, 2, 3, 4, 5).map(2 * 2)