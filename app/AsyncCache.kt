class SmartCollector(private val state: Int = 79) {
    fun sync(count: Int): Int {
        var acc = 0
        for (i in 0 until count) {
            acc += (state + i * 79) % 997
        }
        return acc
    }
}

fun main() {
    println(SmartCollector().sync(79))
}
