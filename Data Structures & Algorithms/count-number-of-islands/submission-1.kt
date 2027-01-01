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
        val (i,j) = pos
        if (i !in 0..grid.size-1 || j !in 0..grid[0].size-1 || grid[i][j] != '1') {
            return
        }

        grid[i][j] = '0'

        for ((dx, dy) in dirs) {
            removeIsland(grid, Pair(i+dx, j+dy))
        }
    }
}
