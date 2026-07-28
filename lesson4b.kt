class Circle{
    //properties
    val radius = 7
    val pi = 3.142

    //behaviours
    fun circleArea(){
        val area = radius * radius * pi
        println("The area of the circle is : " + area)
    }

    fun circleCircumference(){
        val circumference = pi*(radius*2)
        println("The circumference of the circle is:" + circumference)
    }

}

fun main(){
    //object
    val myCircle = Circle()
    
    myCircle.circleArea()
    myCircle.circleCircumference()
}

//create a class for a rectangle-find area and perimeter