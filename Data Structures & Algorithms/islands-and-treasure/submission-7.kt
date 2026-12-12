class Solution {

    fun islandsAndTreasure(grid: Array<IntArray>) {
        for (i in 0 until grid.size) {
            for (j in 0 until grid[0].size) {
                if (grid[i][j] == 0) {
                    setMinTreasureDist(grid, Pair(i,j))
                }
            }
        } 
    }

    private val dirs = listOf(Pair(1,0), Pair(-1,0), Pair(0,1), Pair(0,-1))

    fun setMinTreasureDist(
        grid: Array<IntArray>, 
        treasurePos: Pair<Int,Int>, 
    ) {
        
        val visited = mutableSetOf<Pair<Int,Int>>()
        var queue = mutableSetOf<Pair<Int,Int>>(treasurePos)
        var dist = 0

        while (queue.size > 0) {
            val nextQueue = mutableSetOf<Pair<Int,Int>>()

            for (pos in queue) {
                val (i,j) = pos
                if (visited.contains(pos)) {
                    continue
                }
                visited.add(pos)
                grid[i][j] = min(grid[i][j], dist)

                for (dir in dirs) {
                    val (dx, dy) = dir
                    val a = i+dx; val b = j+dy
                    val isLandCell = (a in (0..grid.lastIndex) && b in (0..grid[0].lastIndex) && grid[a][b] > 0)
                    if (isLandCell && !visited.contains(Pair(a,b)) && grid[a][b] > dist+1) {
                        nextQueue.add(Pair(a,b))
                    }
                }
            }
            queue = nextQueue
            dist++
        }
    }
}
