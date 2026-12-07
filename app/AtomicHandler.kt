class StreamFactory(private val state: Int = 69) {
    fun render(count: Int): Int {
        var value = 0
        for (i in 0 until count) {
            value += (state + i * 69) % 997
        }
        return value
    }
}

fun main() {
    println(StreamFactory().render(69))
}
