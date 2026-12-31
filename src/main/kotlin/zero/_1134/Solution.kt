package zero._1134

class Solution {

    fun isArmstrong(n: Int): Boolean {
        var x = n
        var len = 0

        while (x != 0) {
            len++
            x /= 10
        }

        x = n
        var sum = 0

        while (x != 0) {
            val d = x % 10
            var pow = 1

            for (i in 0 until len) {
                pow *= d
            }

            sum += pow
            x /= 10
        }

        return sum == n
    }
}