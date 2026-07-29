//inheritance in kotlin
open class man{
    //properties
    var name = "Name"

    fun lie(){
        println("The president can lie")
    }

    fun home(){
        println("The president will Go home")
    }

}
class politician : man(){
    fun promise(){
        println("The politician can promise")
    }
}
fun main(){
    //object
    var thePolitician = politician()

    thePolitician.home()
    thePolitician.lie()
}