


enum class Language {
    KA, EN
}
fun numberToGeorgian(number : Int) : String {
    if (number == 1000) return "ათასი"
    val ones = arrayOf("", "ერთი", "ორი", "სამი", "ოთხი", "ხუთი", "ექვსი", "შვიდი", "რვა", "ცხრა")
    val teens = arrayOf("ათი", "თერთმეტი", "თორმეტი", "ცამეტი", "თოთხმეტი", "თხუთმეტი", "თექვსმეტი", "ჩვიდმეტი", "თვრამეტი", "ცხრამეტი")
    val tens = arrayOf("", "", "ოცი", "ოცდაათი", "ორმოცი", "ორმოცდაათი", "სამოცი", "სამოცდაათი", "ოთხმოცი", "ოთხმოცდაათი")
    val hundreds = arrayOf("", "ას", "ორას", "სამას", "ოთხას", "ხუთას", "ექვსას", "შვიდას", "რვაას", "ცხრაას")
    var n  = number
    var result = ""

    if(n >= 100){
        result += hundreds[n / 100]
        n %= 100
        result += if(n > 0 ) {
            ""
        }else {
            "ი"
        }
    }
    when{
        n in 10 .. 19 ->result += teens[n - 10]
        n >= 20 ->{ result += tens[n /10]
            if (n % 10 != 0) {
                result += "-${ones[n % 10]}"
            }
        }
        n > 0 -> result += ones[n]
    }
    return result
}
        fun numberToEnglish(number : Int) : String{
            if (number == 1000) return "one thousand"
            val ones = arrayOf("","one","two","three","four","five","six","seven","eight","nine")
            val teens = arrayOf("ten","eleven","twelve","thirteen","fourteen","fifteen","sixteen","seventeen","eighteen","nineteen")
            val tens = arrayOf("","","twenty","thirty","forty","fifty","sixty","seventy","eighty","ninety")
            val hundreds = arrayOf("","one hundred","two hundred","three hundred","for hundred","five hundred","six hundred","seven hundred","eight hundred","nine hundred")
            var n = number
            var result = ""
            if (n >= 100) {
                result += hundreds[n / 100]
                n %= 100
                if (n > 0 ) {
                    result += ""
                }
            }
            when{
                n in 10 .. 19 -> result += teens[n-10]
                n >= 20 -> {result += tens[n /10]
                    if (n % 10 != 0){
                        result += "-${ones[n % 10]}"
                    }
                }
                n > 0 -> result += ones[n]

            }
            return result

        }
fun convertNumber(number : Int,language: Language) :String {
    return when (language){
        Language.KA->
            numberToGeorgian(number)
        Language.EN->
            numberToEnglish(number)
    }
}
fun  main(){

    var number : Int
    while(true){
        print("შეიყვანე რიცხვი (1-1000)")
        val input = readln()
        try {
            number = input.toInt()
            if (number in 1..1000){
                break
            }else{println("შეცდომა რიცხვი უნდა იყოს 1-დან 1000-მდე.")
            }
        }catch(_: NumberFormatException){
            println("შეიყვანეთ მხოლოდ რიცხვი!")
        }
    }

    for (i in 1..5) {
        //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
        // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
        println("i = $i")
    }
}