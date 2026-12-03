fun main() = println(
    generateSequence(::readlnOrNull)
        .flatMapIndexed { y, r -> r.mapIndexedNotNull { x, c -> (x to y).takeIf { c == '#' } } }
        .toSet()
        .run {
            flatMapIndexed { i, first ->
                drop(i + 1).map { second -> first to second }
            }
            .count { (a, b) ->
                b.first - (b.second - a.second) to b.second + (b.first - a.first) in this
                        && a.first - (b.second - a.second) to a.second + (b.first - a.first) in this
            } / 2
        }
)