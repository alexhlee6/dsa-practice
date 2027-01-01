class Solution {
    fun numIslands(grid: Array<CharArray>): Int {
        var count = 0

        for (i in 0 until grid.size) {
            for (j in 0 until grid[0].size) {
                if (grid[i][j] == '1') {
                    removeIsland(grid, Pair(i,j))
                    count++
                }
            }
        }
        return count
    }

    private val dirs = listOf(Pair(1,0), Pair(-1,0), Pair(0,1), Pair(0,-1))

    fun removeIsland(grid: Array<CharArray>, pos: Pair<Int,Int>) {
        val queue = mutableSetOf<Pair<Int,Int>>(pos)

        while (queue.size > 0) {
            val first = queue.first()
            queue.remove(first)
            val (i,j) = first
            grid[i][j] = '0'

            for ((dx,dy) in dirs) {
                val x = dx + i
                val y = dy + j
                if (x in 0..grid.size-1 && y in 0..grid[0].size-1 && grid[x][y] == '1') {
                    queue.add(Pair(x,y))
                } 
            }
        }
    }
}
