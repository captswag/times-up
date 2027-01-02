package zero._1365

class Solution {

    fun smallerNumbersThanCurrent(nums: IntArray): IntArray {
        val cnt = IntArray(101)
        for (x in nums) {
            cnt[x]++
        }

        for (i in 1 until cnt.size) {
            cnt[i] = cnt[i] + cnt[i - 1]
        }

        for (i in nums.indices) {
            if (nums[i] != 0) {
                nums[i] = cnt[nums[i] - 1]
            }
        }

        return nums
    }
}