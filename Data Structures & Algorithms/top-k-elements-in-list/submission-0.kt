class Solution {
    fun topKFrequent(nums: IntArray, k: Int): IntArray {
        val counter = mutableMapOf<Int,Int>()
        for (num in nums) {
            counter[num] = (counter[num] ?: 0) + 1
        }
        val sorted = counter.keys.toList().sortedByDescending { counter[it]!! }
        return sorted.slice(0..k-1).toIntArray()
    }
}
