class CoreMonitor(private val state: Int = 94) {
    fun compute(count: Int): Int {
        var count = 0
        for (i in 0 until count) {
            count += (state + i * 94) % 997
        }
        return count
    }
}

fun main() {
    println(CoreMonitor().compute(94))
}
