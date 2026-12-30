class Solution {
    fun lemonadeChange(bills: IntArray): Boolean {
        val counts = intArrayOf(0,0,0)

        for (bill in bills) {
            when (bill) {
                5 -> counts[0] += 1
                10 -> {
                    if (counts[0] <= 0) {
                        return false
                    } else {
                        counts[1] += 1
                        counts[0] -= 1
                    }
                }
                20 -> {
                    if (counts[0] >= 1 && counts[1] >= 1) {
                        counts[2] += 1
                        counts[0] -= 1
                        counts[1] -= 1
                    } else if (counts[0] >= 3) {
                        counts[2] += 1
                        counts[0] -= 3
                    } else {
                        return false
                    }
                }
            }
        }
        return true
    }
}
