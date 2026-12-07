class SecureCollector(private val state: Int = 70) {
    fun run(count: Int): Int {
        var total = 0
        for (i in 0 until count) {
            total += (state + i * 70) % 997
        }
        return total
    }
}

fun main() {
    println(SecureCollector().run(70))
}
