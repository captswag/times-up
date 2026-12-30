package zero._760

class Solution {

    fun anagramMappings(nums1: IntArray, nums2: IntArray): IntArray {
        val mp = mutableMapOf<Int, Int>()
        for (i in nums2.indices) {
            mp[nums2[i]] = i
        }

        val res = IntArray(nums1.size)
        for (i in nums1.indices) {
            res[i] = mp.getValue(nums1[i])
        }

        return res
    }
}