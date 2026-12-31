class Solution {
    fun minCostClimbingStairs(cost: IntArray): Int {
        for (i in cost.size-3 downTo 0) {
            val oneStep = cost[i] + cost[i+1]
            val twoStep = cost[i] + cost[i+2]
            cost[i] = min(oneStep, twoStep)
        }
        return min(cost[0], cost[1])
    }
}
