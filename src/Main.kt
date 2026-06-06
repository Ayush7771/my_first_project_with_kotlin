package My_First_Project_With_Kotlin

fun main() {
    //We created a list using Map & assigned String Key to Float Value.
    val itemsList = mapOf(
        "Bubblegum" to 2,
        "Toffee" to 0.2,
        "Ice cream" to 5,
        "Milk chocolate" to 4,
        "Doughnut" to 2.5,
        "Pancake" to 3.2,
    )

    //Now Print "Prices:"

    println("Prices:")

    //now print all items list with prices
    for(item in itemsList){
        println("${item.key}: $${item.value}") //this is the format which we should print all items line by line.
    }

    //Github and sourcecode in description. Thanks.....
}