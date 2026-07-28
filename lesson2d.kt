fun main(){
    //when-if a condition is met for a certain case,the statement gets printed out otherwise,if no condition is met it defaults to the else block

    val marks = 52

    when(marks) {
        in 1 .. 30 -> println("You Failed")
        in 31 .. 50 -> println("You have Average")
        in 51 .. 70 -> println("You are above average")
        in 70 .. 100 -> println("Excellent")
        else -> println("Invalid score")
    }
}
//looping statement for FOR loop and WHILE loop