//funtions with parmeters
//parameters are values that are passed as arguments when invoking a function

fun main(){
    fun sayHello(name:String){
        println("Hello $name,hope you are good")
    }
    //below we invoke our function
    sayHello("John")
    sayHello("James")

    println("====================")
    //below is a function able to calculate the BMI of a person

    fun BMI(weight:Int, height :Double ){

        val answer = weight/(height*height)

        println("the BMI of the person is: $answer kg/m2")
    }
    //invoke
    BMI(78,1.71)
    BMI(69,1.45)
}
//by use of kotlin function that accepts parameters find the simple interest gained after a person invested 55000 in a four years with a net return of 8% per year