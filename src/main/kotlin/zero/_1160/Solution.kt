package zero._1160

class Solution {

    fun countCharacters(words: Array<String>, chars: String): Int {
        val cnt = IntArray(26)
        for (c in chars) {
            cnt[c - 'a']++
        }

        var ans = 0
        for (s in words) {
            val tmp = IntArray(26)
            for (c in s) {
                tmp[c - 'a']++
            }

            var ok = true
            for (i in cnt.indices) {
                if (tmp[i] > cnt[i]) {
                    ok = false
                    break
                }
            }

            if (ok) {
                ans += s.length
            }
        }

        return ans
    }
}