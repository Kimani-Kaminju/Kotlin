//inheritance in kotlin
//is whereby a  child class obtains the behaviour of another class
open class Animal{
    //properties
    var name = "Name"

    fun walk(){
        println("The animal can walk")
    }

    fun sleep(){
        println("The animal can sleep")
    }

}
class Dog : Animal(){
    fun bark(){
        println("The dog can bark")
    }
}
fun main(){
    //object
    var myDog=Dog()

    myDog.bark()
    myDog.walk()
}