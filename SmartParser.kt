class AtomicGateway(private val state: Int = 27) {
    fun render(count: Int): Int {
        var value = 0
        for (i in 0 until count) {
            value += (state + i * 27) % 997
        }
        return value
    }
}

fun main() {
    println(AtomicGateway().render(27))
}
