package zero._1295

class Solution {

    fun findNumbers(nums: IntArray): Int {
        var ans = 0
        for (x in nums) {
            var v = x
            var cnt = 0

            while (v != 0) {
                cnt++
                v /= 10
            }

            if (cnt and 1 == 0) {
                ans++
            }
        }

        return ans
    }
}