object Yapper {

  val greeting:String="Hola memeros"
  val farewell:String="Hasta nunca memeros"
  def main(args: Array[String]): Unit = {
    println("Hello my fellow memeros")
    say(greeting)
    say("Hola, esto es una prueba para el auxiliar 1")
    say(farewell)
  }

  def say(something:String):Unit={
    println(something)
  }
}