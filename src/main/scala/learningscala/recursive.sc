//sealed trait IntList
//final case object End extends IntList
//final case class Pair(head: Int, tail: IntList) extends IntList
//
//val example = Pair(1, Pair(2, Pair(3, End)))
//
//def length: Int =
//  this match {
//    case End => 0
//    case Pair(hd, tl) => 1 + tl.length
//  }

//def sum(example: IntList, total: Int = 1): Int =
//  this match {
//    case End => total
//    case Pair(hd, tl) => sum(tl, total * hd)
//  }

sealed trait Expression
final case class Addition(left: Expression, right: Expression) extends Expression
final case class Subtraction(left: Expression, right: Expression) extends Expression
final case class Number(value: Double) extends Expression
final case class Division(left: Expression, right: Expression) extends Expression
final case class SquareRoot(value: Expression) extends Expression

sealed trait Result
final case class Success(value: Double) extends Result
final case class Failure(reason: String) extends Result

def eval(expression: Expression): Result =
  expression match {
    case Addition(left, right) =>
      (eval(left), eval(right)) match {
        case (Success(l), Success(r)) => Success(l + r)
        case (Failure(l), _) => Failure(l)
        case (_, Failure(r)) => Failure(r)
  }
    case Subtraction(left, right) =>
      (eval(left), eval(right)) match {
        case (Success(l), Success(r)) => Success(l - r)
        case (Failure(l), _) => Failure(l)
        case (_, Failure(r)) => Failure(r)
      }
    case Number(value) => Success(value)
    case Division(left, right) =>
      (eval(left), eval(right)) match {
        case (Success(l), Success(r)) if r == 0 => Failure("Division by zero")
        case (Success(l), Success(r)) => Success(l / r)
        case (Failure(l), _) => Failure(l)
        case (_, Failure(r)) => Failure(r)
      }
    case SquareRoot(value) =>
      eval(value) match {
        case Success(v) if v < 0 => Failure("Square root of negative number")
        case Success(v) => Success(math.sqrt(v))
        case Failure(v) => Failure(v)
      }
  }


//JsValue ::= JsString value: String
//        | JsNumber value: Double
//        | JsBoolean value: Boolean
//        | JsArray value: List[JsValue]
//        | JsObject value: Map[String, JsValue]
//        | JsNull

sealed trait Json {
  def toJsonString: String = this match {
    case JsString(value) => s""""$value""""
    case JsNumber(value) => value.toString
    case JsBoolean(value) => value.toString
    case JsNull => "null"
    case JsArray(value) => s"[${value.map(_.toJsonString).mkString(", ")}]"
    case JsObject(value) => s"{${value.map { case (k, v) => s""""$k": ${v.toJsonString}""" }.mkString(", ")}}"

  }
}
final case class JsString(value: String) extends Json
final case class JsNumber(value: Double) extends Json
final case class JsBoolean(value: Boolean) extends Json
final case class JsArray(value: List[Json]) extends Json
final case class JsObject(value: Map[String, Json]) extends Json
case object JsNull extends Json

