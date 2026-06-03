
def decorate(str: String, left: String = "<<<", right: String = ">>>") =
  left + str + right

decorate("Hello")

val n = 2
if(n > 0)  1
else if(n == 0) 0
else -1

var n = 10
while(n > -1) {
  print(n + " ")
  n -= 1
}

val word = "Christopher"
var product = 1L
for( c <- word) {
  product *= c.toInt
}
println(product)

word.map(_.toInt).product

def product(s: String): Int = {
  s.map(_.toInt).product
}
product("hello")