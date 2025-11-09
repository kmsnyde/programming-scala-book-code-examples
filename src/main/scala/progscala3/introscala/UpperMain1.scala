// src/main/scala/progscala3/introscala/UpperMain1.scala
package progscala3.introscala                                   // <1> declare the package location

object UpperMain1:
  def main(params: Array[String]): Unit =                       // <2> declare an entry point "main method"; inside an "object"
    print("UpperMain1.main: ")
    params.map(s => s.toUpperCase).foreach(s => printf("%s ",s))
    println("")

def main(params: Array[String]): Unit =                         // <3> declare an alternative 'main method'; outside any "object" but still scoped in this package
  print("main: ")
  params.map(s => s.toUpperCase).foreach(s => printf("%s ",s))
  println("")

@main def Hello(params: String*): Unit =                        // <4> declare "main method" entry point with a diff nameand more flexible options
  print("Hello: ")
  params.map(s => s.toUpperCase).foreach(s => printf("%s ",s))
  println("")
