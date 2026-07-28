class Rectangle{
    //properties
    val length = 25
    val width = 10

    //behaviours
    fun rectangleArea(){
        val area = length*width
        println("The area of the rectangle is : " + area)
    }

    fun rectanglePerimeter(){
        val perimeter = ((length*2)+(width*2))
        println("The perimeter of the rectangle is:" + perimeter)
    }

}

fun main(){
    //object
    val myRectangle = Rectangle()
    
    myRectangle.rectangleArea()
    myRectangle.rectanglePerimeter()
}

