fun main() = println(
    generateSequence(::readlnOrNull)
        .groupBy({ it }, { it.toInt() })
        .values
        .sortedBy { it.size }
        .takeLast(3)
        .fold(1) { acc, e -> acc * e.first() }
)