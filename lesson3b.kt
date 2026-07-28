fun main(){
    //while loop-executes code till condition is true
    //syntax
    //initialize,while keyword,condition to be checked,body of while loop ,increement/decrement

    var count = 0

    while (count <= 10){
        println("The number is: $count")

        count = count + 1
    }

    println("====================")
    //example of decrement

    var countDown = 50
    while (countDown >= 15){
        println("The number is:$countDown")

        countDown = countDown - 1
    }

    println("====================")
    //by use of of the while loop,create program to find out the leap yrs btn 2000 and 2030

    var year = 2000

    while(year <= 2030){
        if(year % 4 == 0){
            println(year)

            year += 1
        }
    }

}