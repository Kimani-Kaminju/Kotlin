fun main(){  
    
    fun findSmLg() {
        val number1 = 20
        val number2 = 10
        
        val largest = if (number1 > number2) number1 else number2
        val smallest = if (number1 < number2) number1 else number2
        
        println("The largest number is: $largest")
        println("The smallest number is: $smallest")
    }
    findSmLg()
} 


