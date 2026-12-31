package zero._1047

class Solution {

    fun removeDuplicates(s: String): String {
        val sb = StringBuilder()

        for (c in s) {
            if (sb.isNotEmpty() && sb[sb.length - 1] == c) {
                sb.setLength(sb.length - 1)
            } else {
                sb.append(c)
            }
        }

        return sb.toString()
    }
}