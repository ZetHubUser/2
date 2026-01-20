fun main() {
    val likes = 71
    val message = if (likes % 10 == 1 && likes % 100 != 11) {
        "Понравилось $likes человеку"
    } else {
        "Понравилось $likes людям"
    }
    println(message)
}