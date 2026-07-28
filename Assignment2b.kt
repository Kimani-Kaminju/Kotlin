//program that checks whether a person is elligible to donate blood
//to donate one has to be 45kg and above,must have attained age of 17

fun main() {
   
    val age = 17
    val weight = 50.0

    // Strict if-else if-else structure
    if (age < 17 && weight < 45.0) {
        println("You cant donate blood")
    } else if (age < 17) {
        println("You cant donate blood.You havent met  standard age")
    } else if (weight < 45.0) {
        println("You cant donate blood.You havent met  standard Weight")
    } else {
        println("You can donate")
    }
}