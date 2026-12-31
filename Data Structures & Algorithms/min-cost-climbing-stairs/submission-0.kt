class Solution {
    fun minCostClimbingStairs(cost: IntArray): Int {
        val remainingCost = cost.clone()
        for (i in cost.size-3 downTo 0) {
            val oneStep = cost[i] + remainingCost[i+1]
            val twoStep = cost[i] + remainingCost[i+2]
            remainingCost[i] = min(oneStep, twoStep)
        }
        return min(remainingCost[0], remainingCost[1])
    }
}
