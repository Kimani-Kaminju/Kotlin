//kotlin for loop is used to execute a block of code a fixed number of times

fun main(){
    for (number in 1 .. 10){
        println("The count is:"+number)
    }


    println("====================")

    for (x in 3 .. 70 step 3){
        print("The multiples are :" + x)
    }

    println("====================")

    //find odd numbers from 70 to 100

    for (number in 70 .. 100){
        if(number % 2 !=0 ){
            println("$number is odd")
        }
    }

    println("====================")

    // to print from higher number to lower number

    for (mynumber in 10 downTo 1){
        println("The number reduces to:" +mynumber)
    }

}