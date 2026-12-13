class Solution {
    fun carPooling(trips: Array<IntArray>, capacity: Int): Boolean {
        val arr = IntArray(1001) {0}
        for (trip in trips) {
            val (numPassengers, fromIdx, toIdx) = trip
            arr[fromIdx] += numPassengers
            arr[toIdx] -= numPassengers
        }
        
        var count = 0
        for (i in 0 until arr.size) {
            count += arr[i]
            if (count > capacity) {
                return false
            }
        }
        return true
    }
}
