package zero._1119

class Solution {

    fun removeVowels(s: String): String {
        val sb = StringBuilder()

        for (c in s) {
            if (c != 'a' && c != 'e' && c != 'i' && c != 'o' && c != 'u') {
                sb.append(c)
            }
        }

        return sb.toString()
    }
}