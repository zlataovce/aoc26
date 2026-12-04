fun main() = println(
    generateSequence(::readlnOrNull)
        .joinToString("")
        .let { barcode ->
            (1..barcode.length).first { len ->
                arrayOfNulls<Char>(len).let { arr ->
                    barcode
                        .withIndex()
                        .filter { it.value != '?' }
                        .all { (i, insn) ->
                            ((arr[i % len] ?: insn) == insn)
                                .takeIf { it }?.also { arr[i % len] = insn } ?: false
                        }
                }
            }
        }
)
