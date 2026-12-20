class Solution {
    fun isAlienSorted(words: Array<String>, order: String): Boolean {
        val letterIndices = mutableMapOf<Char, Int>()
        for (i in 0 until order.length) {
            val char = order[i]
            letterIndices[char] = i
        }

        val numStrs = words.map { word -> 
            word.toCharArray().map { char -> 
                val digit = letterIndices.getValue(char).toString()
                if (digit.length == 1) "0${digit}" else digit
            }.joinToString("")
        }

        val sorted = numStrs.sorted()
        for (i in 0 until sorted.size) {
            if (numStrs[i] != sorted[i]) {
                return false
            }
        }

        return true
    }
}
