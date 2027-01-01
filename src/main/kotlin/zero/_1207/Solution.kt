package zero._1207

class Solution {

    fun uniqueOccurrences(arr: IntArray): Boolean {
        val cnt = IntArray(2001)
        for (x in arr) {
            cnt[x + 1000]++
        }

        val st = mutableSetOf<Int>()
        for (x in cnt) {
            if (x > 0) {
                if (x in st) {
                    return false
                } else {
                    st.add(x)
                }
            }
        }

        return true
    }
}