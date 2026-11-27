//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
   val fruits=mutableMapOf<Int, String>(1 to "apple", 2 to "banana")
//    fruits.put(3, "pineapple")
//    fruits.remove(1)
//    println(fruits)

//    val people= mutableMapOf<Int, Person>(
//        1 to Person("Alice", 29),
//        2 to Person("Bob", 31),
//    )
//    println(people)

//    val numbers=listOf(1,2,3,4,5)
//    val numberString=numbers.map { "Number $it" }
//    println(numberString)

    val listOfList=listOf(
        listOf(1,2),
        listOf(3,4),
        listOf(5,6)
    )

//    val flatList=listOfList.flatMap { it }
//    println(flatList)

//    val numberDuplicate=listOf(1,2,3,1,5,2,4)
//    val distinctNumber=numberDuplicate.distinct()
//
//    println(distinctNumber)


//    val number=listOf(1,2,3,4,5)
//    val newNumber=number.filter { it%2==0 }
//    println(newNumber)


//    val newNumber=number.filterNot { it%2==0 }
//    println(newNumber)
//    qo'shish
//    val list1=listOf(1,2)
//    val list2=listOf(3,4)
//    val list3=list1 + list2
//    println(list3)


    val numbers=listOf(1,2,3,4,5)
    val maxNumber=numbers.max()
    println(maxNumber)


}