class Solution {
    fun singleNumber(nums: IntArray): Int {
        var curr = nums[0]
        for (i in 1 until nums.size) {
            curr = (curr xor nums[i])
        }
        return curr
    }
}
