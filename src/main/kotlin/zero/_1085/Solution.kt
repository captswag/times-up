package zero._1085

class Solution {

    fun sumOfDigits(nums: IntArray): Int {
        var i = 0
        var mn = nums[i++]

        while (i < nums.size) {
            mn = Math.min(mn, nums[i])
            i++
        }

        var sum = 0
        while (mn != 0) {
            sum += (mn % 10)
            mn /= 10
        }

        return if (sum and 1 == 1) 0 else 1
    }
}