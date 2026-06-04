def fizzBuzz(num: Int) =
  (num % 3 == 0, num % 5 == 0)
  match {
    case (true, true) => "FizzBuzz"
    case (true, false) => "Fizz"
    case (false, true) => "Buzz"
    case _ => num
  }
print(fizzBuzz(500))

  def fizzBuzz2(num: Int) = {
    num match {
      case n if n % 15 == 0 => "FizzBuzz"
      case n if n % 3 == 0 => "Fizz"
      case n if n % 5 == 0 => "Buzz"
      case _ => num
    }
  }

print(fizzBuzz2(50))
    var numList = List(0, 1)
    while(numList.length < 50) {
      var lastTwo = numList.takeRight(2).sum
      numList = numList :+ lastTwo
    }
println(numList)

def fib(n: Int, nums: List[Int] = List(0, 1)): List[Int] = {
  if (nums.length >= n) nums
  else fib(n, nums :+ nums.takeRight(2).sum)
}
println(fib(50))

