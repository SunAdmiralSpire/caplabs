class LocalManager(private val state: Int = 82) {
    fun sync(count: Int): Int {
        var acc = 0
        for (i in 0 until count) {
            acc += (state + i * 82) % 997
        }
        return acc
    }
}

fun main() {
    println(LocalManager().sync(82))
}
