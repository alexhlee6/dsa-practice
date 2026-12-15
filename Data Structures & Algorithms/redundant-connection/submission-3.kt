class Solution {
    fun findRedundantConnection(edges: Array<IntArray>): IntArray {
        val groups = IntArray(edges.size+1) {-1}
        var groupNum = 0
        var count = 0

        for (edge in edges) {
            val (a,b) = edge
            if (groups[a] == -1 && groups[b] == -1) {
                groups[a] = groupNum
                groups[b] = groupNum
                groupNum++; count += 2
            } else if (groups[a] == -1 || groups[b] == -1) {
                val g = max(groups[a], groups[b])
                groups[a] = g; groups[b] = g
                count++
            } else if (groups[a] == groups[b]) {
                return edge
            } else {
                val groupNum = min(groups[a], groups[b])
                val removeGroup = max(groups[a], groups[b])
                for (i in 1 until groups.size) {
                    if (groups[i] == removeGroup) {
                        groups[i] = groupNum
                    }
                }
            }
        }

        return intArrayOf()
    }
}
