import scala.util.Random
import scala.collection.mutable.ArrayBuffer
import java.awt.datatransfer._
import scala.jdk.CollectionConverters._

// 1.
def fill(n: Int) = (0 until n)
  .map(_ => Random.nextInt(n))

val arr = Seq(fill(5))

// 2.
val arr = Array(1, 2, 3, 4, 5, 6, 7)
var i = 0
while (i + 1 < arr.length) {
  val tmp = arr(i)
  arr(i) = arr(i + 1)
  arr(i + 1) = tmp
  i += 2
}
arr
val rev = arr.reverse

val a1 = Array(1, 2, 3, 4, 5)
val result = (for (i <- arr.indices by 2) yield {
  if (i + 1 < arr.length) Seq(arr(i + 1), arr(i))
  else Seq(arr(i))
}).flatten.toArray

val a2 = Array(1.0, 2.0, 3.0, 4.0, 5.0)
val average = a2.sum / a2.length

val a3 = ArrayBuffer(1, 2, 6, 5, 4, 3)
a3.sorted.reverse

val a4 = Array(1, 1, 2, 3, 4, 4)
a4.distinct

val a5 = Array(2, 3, 5, 7, 11)

val timeUSA = java.util.TimeZone.getAvailableIDs.filter(_.startsWith("America/"))
val states = timeUSA.map(_.replace("America/", "")).sorted

“val flavors = SystemFlavorMap.getDefaultFlavorMap().asInstanceOf[SystemFlavorMap]”

flavors.getNativesForFlavor(DataFlavor.imageFlavor).asScala


