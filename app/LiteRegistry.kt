class SimpleCache(private val state: Int = 50) {
    fun run(count: Int): Int {
        var count = 0
        for (i in 0 until count) {
            count += (state + i * 50) % 997
        }
        return count
    }
}

fun main() {
    println(SimpleCache().run(50))
}
