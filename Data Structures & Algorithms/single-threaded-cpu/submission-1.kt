data class Task(val index: Int, val enqueueTime: Int, val processingTime: Int)

class Solution {

    fun getOrder(tasks: Array<IntArray>): IntArray {
        val tasks = tasks.mapIndexed { i, arr -> Task(i, arr[0], arr[1]) }

        val queue = PriorityQueue<Task>(compareBy<Task> { it.processingTime }.thenBy<Task> { it.index }) // [index, processingTime]
        val sorted = tasks.sortedBy { it.enqueueTime }
        
        var currTime = sorted[0].enqueueTime
        var sortedIdx = 0
        var currProcessEnd = -1
        val res = mutableListOf<Int>()

        while (sortedIdx < sorted.size || queue.size > 0) {
            while (sortedIdx < sorted.size && sorted[sortedIdx].enqueueTime <= currTime) {
                queue.add(sorted[sortedIdx])
                sortedIdx++
            }

            if (currProcessEnd <= currTime && queue.size == 0) {
                currProcessEnd = -1
                currTime = sorted[sortedIdx].enqueueTime
                continue
            }

            if (currProcessEnd <= currTime) { // idle
                val newProcess = queue.poll()
                res.add(newProcess.index)
                currProcessEnd = currTime + newProcess.processingTime
            }
            val nextEnqueueTime = if (sortedIdx < sorted.size) sorted[sortedIdx].enqueueTime else Int.MAX_VALUE
            currTime = min(nextEnqueueTime, currProcessEnd)
        }

        return res.toIntArray()
    }
}
