class Solution {
    fun findRedundantConnection(edges: Array<IntArray>): IntArray {
        val groups = mutableMapOf<Int, Set<Int>>()
        for (edge in edges) {
            val (a,b) = edge

            val set1 = groups[a] ?: setOf<Int>(a)
            val set2 = groups[b] ?: setOf<Int>(b)

            if (groups.contains(a) && groups.contains(b) && set1 == set2) {
                return edge
            }

            if (groups.contains(a) || groups.contains(b)) {
                val newSet = set1 + set2
                for (i in newSet) {
                    groups[i] = newSet
                }
            } else {
                val newSet = setOf(a,b)
                groups[a] = newSet
                groups[b] = newSet
            }
        }
        return intArrayOf()
    }
}
