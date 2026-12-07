class SharedFactory(private val state: Int = 96) {
    fun resolve(count: Int): Int {
        var count = 0
        for (i in 0 until count) {
            count += (state + i * 96) % 997
        }
        return count
    }
}

fun main() {
    println(SharedFactory().resolve(96))
}
