// Transforming Arrays - do not modify the original array
// but create a new one
val arr = Array(13, 2, 3, 5, 7, 8, 11)
val arrString = List("Mary", "had", "a", "little", "lamb")

val result = for(elem <- arr) yield elem * 2
//next 3 are doing the same thing
val result2 = for(elem <- arr if elem % 2 == 0) yield elem * 2
val result3 = arr.filter(_ % 2 == 0).map(_ * 2)
val result4 = arr filter {_ % 2 == 0} map {_ * 2}

// common algorithms
arr.sum // total added together
arr.max
arr.min
arrString.max // gets the longest word - does not work on Strings
arr.sorted // lowest - highest
arrString.sorted // sortes by unicode value so uppercase is lower than lowercase
arr.sortWith(_ > _) // shows values by descending
arrString.sortWith(_ > _)
arr.sorted.mkString(" and ") // adds 'and' between each value and makes whole thing string
arr.mkString("<", ", ", ">") //first and last are before and after middle is between elements
arr.toString // just give type and memory address not contents!
//======= many many more...

val matrix = Array.ofDim[Int](2, 3)
// row 0: [0, 0, 0]
// row 1: [0, 0, 0]

matrix(0)(1) = 5
// row 0: [0, 5, 0]
// row 1: [0, 0, 0]

