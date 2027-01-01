package zero._1165

class Solution {

    fun calculateTime(keyboard: String, word: String): Int {
        val mp = IntArray(26)
        for (i in keyboard.indices) {
            mp[keyboard[i] - 'a'] = i
        }

        var cur = 0
        var ans = 0

        for (c in word) {
            val nxt = mp[c - 'a']
            ans += Math.abs(nxt - cur)
            cur = nxt
        }

        return ans
    }
}