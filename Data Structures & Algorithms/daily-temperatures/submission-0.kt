class Solution {
    fun dailyTemperatures(temp: IntArray): IntArray {
        val result = IntArray(temp.size) {0}

        val stack = mutableListOf<Pair<Int,Int>>()

        for (i in 0 until temp.size) {
            if (stack.isEmpty()) {
                stack.add(Pair(i, temp[i]))
                continue
            } else {
                while (!stack.isEmpty() && stack.last().second < temp[i]) {
                    val last = stack.removeLast()
                    val numDays = i - last.first 
                    result[last.first] = numDays
                }
                stack.add(Pair(i, temp[i]))
            }
        }

        return result
    }

}
