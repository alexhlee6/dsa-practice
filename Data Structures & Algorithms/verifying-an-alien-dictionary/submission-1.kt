class Solution {
    fun isAlienSorted(words: Array<String>, order: String): Boolean {
        val letterIndices = mutableMapOf<Char, Int>()
        for (i in 0 until order.length) {
            val char = order[i]
            letterIndices[char] = i
        }

        fun isCorrectOrder(word1: String, word2: String): Boolean {
            if (word1 == word2) {
                return true
            }
            for (i in 0 until min(word1.length, word2.length)) {
                if (word1[i] == word2[i]) {
                    continue
                } 
                val num1 = letterIndices.getValue(word1[i])
                val num2 = letterIndices.getValue(word2[i])
                if (num1 < num2) {
                    return true
                } else {
                    return false
                }
            }
            return (word1.length <= word2.length) 
        }

        for (i in 1 until words.size) {
            val word1 = words[i-1]
            val word2 = words[i]
            if (!isCorrectOrder(word1, word2)) {
                return false
            }
        }

        return true
    }

}
