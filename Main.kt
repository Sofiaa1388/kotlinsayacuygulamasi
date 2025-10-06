fun main() {
    // ilk sayac belirlenir
    var sayac = 7  

    // Program sonsuz dongude calisir
    while (true) {
        println("Sayaç: $sayac")
        print("Seçiminizi yapın (+, -, 0, q): ")

        // yazdigini okur
        val secim = readLine()

        // secime gore islem yapar
        when (secim) {
            "+" -> sayac++               
            "-" -> sayac--               
            "0" -> sayac = 0             
            "q" -> {                     
                println("Program bitti!")
                break
            }
            else -> println("Geçersiz seçim") 
        }
    }
}
