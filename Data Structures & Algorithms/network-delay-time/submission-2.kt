class Solution {
    fun networkDelayTime(times: Array<IntArray>, n: Int, k: Int): Int {
        val minTimes = IntArray(n+1) {-1}
        // minTimes[k] = 0

        val timesMap = mutableMapOf<Int, MutableList<IntArray>>()
        for (arr in times) {
            val source = arr[0]
            val list = timesMap[source] ?: mutableListOf<IntArray>()
            list.add(arr)
            timesMap[source] = list 
        }

        populateMinTimes(k, timesMap, minTimes)
        

        var maxTime = Int.MIN_VALUE
        for (i in 1 until minTimes.size) {
            if (minTimes[i] < 0) {
                return -1
            } 
            maxTime = max(maxTime, minTimes[i])
        }
        return maxTime
    }

    fun populateMinTimes(
        source: Int, 
        timesMap: Map<Int, List<IntArray>>, 
        minTimes: IntArray,
        currTime: Int = 0,
    ) {
        val lastMinTime = minTimes[source]
        if (lastMinTime == -1 || lastMinTime > currTime) {
            minTimes[source] = currTime
        } else {
            return
        }
        
        val vecs = timesMap[source] 
        if (vecs == null) {
            return
        }

        for (vec in vecs) {
            val (u, v, t) = vec
            populateMinTimes(v, timesMap, minTimes, currTime + t)
        }
    }
}
