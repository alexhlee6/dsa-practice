class Solution {
    fun canPartitionKSubsets(nums: IntArray, k: Int): Boolean {
        var sum = 0
        
        for (num in nums) {
            sum += num
        }
        if (sum % k != 0) {
            return false
        }
        nums.sortDescending()
        val sums = PriorityQueue<Int>()
        for (i in 1..k) {
            sums.add(0)
        }

        for (i in 0 until nums.size) {
            val num = nums[i]
            val smallest = sums.poll()
            sums.add(smallest + num)
        }

        while (sums.size > 0) {
            val smallest = sums.poll()
            if (smallest != (sum / k)) {
                return false
            }
        }
        return true


    }
}
