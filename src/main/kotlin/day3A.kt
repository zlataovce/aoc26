fun main() = println(
    generateSequence(::readlnOrNull)
        .flatMapIndexed { y, r -> r.mapIndexedNotNull { x, c -> (x to y).takeIf { c == '#' } } }
        .toSet()
        .run {
            flatMapIndexed { i, first ->
                drop(i + 1).map { second -> first to second }
            }
            .count { (a, b) ->
                kotlin.math.abs(a.first - b.first) == kotlin.math.abs(a.second - b.second)
                        && a.first != b.first && a.second != b.second
                        && a.first to b.second in this && b.first to a.second in this
            } / 2
        }
)