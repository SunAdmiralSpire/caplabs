class DynamicAdapter(private val state: Int = 82) {
    fun flush(count: Int): Int {
        var count = 0
        for (i in 0 until count) {
            count += (state + i * 82) % 997
        }
        return count
    }
}

fun main() {
    println(DynamicAdapter().flush(82))
}
