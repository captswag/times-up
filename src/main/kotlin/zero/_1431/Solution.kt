package zero._1431

class Solution {

    fun kidsWithCandies(candies: IntArray, extraCandies: Int): List<Boolean> {
        var i = 0
        var mx = candies[i]
        i++

        while (i < candies.size) {
            if (candies[i] > mx) {
                mx = candies[i]
            }
            i++
        }

        val ans = mutableListOf<Boolean>()
        for (x in candies) {
            ans.add(x + extraCandies >= mx)
        }

        return ans
    }
}