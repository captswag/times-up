package zero._1133

class Solution {

    fun largestUniqueNumber(nums: IntArray): Int {
        val cnt = IntArray(1001)
        for (x in nums) {
            cnt[x]++
        }

        var ans = -1
        for (x in nums) {
            if (cnt[x] == 1) {
                ans = Math.max(ans, x)
            }
        }

        return ans
    }
}