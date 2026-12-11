class Solution {
    fun isInterleave(s1: String, s2: String, s3: String): Boolean {
        if (s3.length == 0) {
            return s1.length + s2.length == 0
        } else if (s1.length == 0 || s2.length == 0) {
            return s3 == s1 || s3 == s2
        } else if (s3.length != s1.length + s2.length) {
            return false
        }
        return isInterleave(s1, s2, s3, 0, 0, 0)
    }

    val memo = mutableMapOf<Triple<Int,Int,Int>, Boolean>()

    fun isInterleave(s1: String, s2: String, s3: String, idx1: Int, idx2: Int, idx3: Int): Boolean {
        if (idx3 > s3.length) {
            return true
        } else if (idx1 > s1.length || idx2 > s2.length) {
            return false
        } else if (idx3 == s3.length-1) {
            return (idx1 < s1.length && s1[idx1] == s3[idx3]) || (idx2 < s2.length && s2[idx2] == s3[idx3])
        }

        val key = Triple(idx1, idx2, idx3) 
        if (memo.contains(key)) {
            return memo.getValue(key)
        }

        val char = s3[idx3]
        val res1 = if (idx1 < s1.length && s1[idx1] == char) {
            isInterleave(s1, s2, s3, idx1+1, idx2, idx3+1)
        } else false 

        val res2 = res1 || (
            if (idx2 < s2.length && s2[idx2] == char) {
                isInterleave(s1, s2, s3, idx1, idx2+1, idx3+1)
            } else false
        )

        memo[key] = res1 || res2
        return res1 || res2
    }
}
