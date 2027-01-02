package zero._1394

class Solution {

    fun findLucky(arr: IntArray): Int {
        val cnt = IntArray(501)
        for (x in arr) {
            cnt[x]++
        }

        for (i in cnt.size - 1 downTo 1) {
            if (i == cnt[i]) {
                return i
            }
        }

        return -1
    }
}