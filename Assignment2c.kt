fun main() {

    fun SimpleInterest(principle: Int, time: Int, rate: Double) {

        val interest = principle * time * (rate / 100)
        
        println("the simple interest gained is: KSh $interest")
    }
   
    SimpleInterest(55000, 4, 8.0)
}
