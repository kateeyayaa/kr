fun main() {

        println("введи имя абонента")
        val name = readLine()!!
        if (name == "") {
            println("введите имя!")
            return
        }
        println("введи номер абонента")
        val phone = readLine()!!
        if (phone == "") {
            println("введите номер!")
            return
        }

        println("введи баланс")
        val balanc = readLine()!!.toDouble()
        if (balanc<0) {
            println("баланс не может быть меньше 0!")
            return
        }
        val abonent=abonent(name,phone,balanc)
    println("\nинформация об абоненте")
    abonent.info()
    println("введите сумму пополнение")
    val toup = readLine()!!.toDouble()
    if (toup <= 0) {
        println("пополнить нельзя!")
        return
    }
    abonent.countbalance(toup)
    println("введите стоимость звонка")
    val call = readLine()!!.toDouble()
    if (call <= 0) {
    println("стоимость звонка не может быть отрицательной!")
    return
}
    abonent.makecal(call)
}
