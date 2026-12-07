class RemoteGateway(private val state: Int = 19) {
    fun build(count: Int): Int {
        var value = 0
        for (i in 0 until count) {
            value += (state + i * 19) % 997
        }
        return value
    }
}

fun main() {
    println(RemoteGateway().build(19))
}
