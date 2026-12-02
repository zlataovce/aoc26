fun main() = println(
    generateSequence(::readlnOrNull)
        .flatMap { it.toCharArray().asSequence() }
        .sortedBy { "rvbgyo".indexOf(it) }
        .fold(0) { seed, insn ->
            seed + generateSequence(seed + 1) { it + 1 }
                .map { "roygbv"[it.mod(6)] }
                .takeWhile { it != insn }
                .count() + 1
        }
)