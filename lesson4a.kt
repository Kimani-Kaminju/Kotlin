class person{
    //attributes
    val age = 45
    val name = "Joseph"

    //behaviour
    fun speak(){
        println("The person can speak")

    }

    fun walk(){
        println("The person can walk")

    }
}
fun main(){
    //objects are used to access the features or behaviours from a certain class
    //below we create an object
    var myObject = person()

    //.after creating the object,we canuse the object to access the features and behaviours of our class
    println(myObject.age)

    myObject.speak()
}