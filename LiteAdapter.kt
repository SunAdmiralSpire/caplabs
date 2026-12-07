class SmartClient(private val state: Int = 37) {
    fun fetch(count: Int): Int {
        var value = 0
        for (i in 0 until count) {
            value += (state + i * 37) % 997
        }
        return value
    }
}

fun main() {
    println(SmartClient().fetch(37))
}
