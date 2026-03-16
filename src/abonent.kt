class abonent (
    var Name: String,
    var Phonenumber: String,
    var Balance: Double )
{
    fun info(){
        println("имя "+Name)
        println("телефон "+Phonenumber)
        println("баланс "+Balance)
    }
          fun countbalance(amount:Double) {
              Balance+=amount
              println("Баланс пополнен на $amount")
          }

    fun makecal(cost: Double)
    {
        if (Balance>=cost) {
            Balance -= cost
            println("звонок завершен. стоимость $cost, баланс $Balance")
        }
            else
                println("недостаточно средств")

    }
}