package zero._806

class Solution {

    fun numberOfLines(widths: IntArray, s: String): IntArray {
        var lc = 1
        var pixels = 0

        for (c in s) {
            pixels += widths[c - 'a']
            if (pixels > 100) {
                lc++
                pixels = widths[c - 'a']
            }
        }

        return intArrayOf(lc, pixels)
    }
}