class Solution {
    fun partition(s: String): List<List<String>> {
        return getSubstrings(s, 0)
    }

    fun getSubstrings(s: String, idx: Int): List<List<String>> {
        var res = mutableListOf<List<String>>()

        if (idx >= s.length) {
            res.add(listOf())
            return res
        } else if (idx == s.length-1) {
            res.add(listOf(s.substring(idx,idx+1)))
            return res
        }

        var builder = StringBuilder()
        var i = idx 

        while (i < s.length) {
            if (isPalindrome(s, idx, i)) {
                val curr = s.substring(idx, i+1)
                val nextRes = getSubstrings(s, i+1)
                res += (nextRes.map { listOf(curr) + it })
            }
            i++
        }
        return res
    }

    fun isPalindrome(s: String, i: Int, j: Int): Boolean {
        var diff = 0
        while (i+diff < j-diff) {
            if (s[i+diff] != s[j-diff]) {
                return false
            }
            diff++
        }
        return true
    }
}
