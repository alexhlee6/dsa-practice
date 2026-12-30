class Solution {
    fun search(nums: IntArray, target: Int): Boolean {
        var left = 0; var right = nums.size-1
        var origStart = -1

        if (nums[left] == nums[right]) {
            origStart = right 
            while (origStart > 0 && nums[origStart-1] <= nums[origStart]) {
                origStart--
            }
        } else {
            while (left < right) {
                val mid = (left + right) / 2
                if (nums[mid] <= nums[right]) {
                    right = mid 
                } else {
                    left = mid + 1
                }
            }
            origStart = left
        }


        if (target >= nums[origStart] && target <= nums[nums.size-1]) {
            left = origStart; right = nums.size-1
        } else {
            left = 0; right = origStart - 1
        }

        while (left <= right) {
            val mid = (left + right) / 2
            if (nums[mid] == target) {
                return true
            } else if (target < nums[mid]) {
                right = mid - 1
            } else {
                left = mid + 1
            }
        }
        return false
    }
}
