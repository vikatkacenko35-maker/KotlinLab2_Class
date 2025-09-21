fun main(){
   //val month = listOf("Python", "Kotlin", "C#", "c++", "Java")
    //println(month[0])
    //println(month.size)
    //println("Kotlin" in month)
    print("Введите ноер месяца: ")
    val month = readln().toInt()
    val ml = listOf(31,28,31,30,31,30,31,30,31,30,31,30)
    if (month in 1..12) {
        val days = ml[month - 1]
        println("В этом месяце $days дней")
    }else{
        println("Некорректный номер месяца")
    }

}


