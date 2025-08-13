package nicestring

fun String.isNice(): Boolean {
    val noForbiddenSubstrings = !this.contains("bu") && !this.contains("ba") && !this.contains("be")
    val hasEnoughVowels = this.count { it in "aeiou" } >= 3
    val hasDoubleLetter = this.zipWithNext().any { it.first == it.second }

    val conditionsSatisfied = listOf(noForbiddenSubstrings, hasEnoughVowels, hasDoubleLetter).count { it }

    return conditionsSatisfied >= 2
}