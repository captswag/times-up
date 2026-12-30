package zero._724

class Solution {

    fun pivotIndex(nums: IntArray): Int {
        var left = 0
        var right = 0

        for (x in nums) {
            right += x
        }

        for (i in nums.indices) {
            right -= nums[i]
            if (left == right) {
                return i
            }
            left += nums[i]
        }

        return -1
    }
}