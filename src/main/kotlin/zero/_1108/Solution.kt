package zero._1108

class Solution {

    fun defangIPaddr(address: String): String {
        val res = CharArray(address.length + 6)
        var i = 0

        for (c in address) {
            if (c == '.') {
                res[i++] = '['
                res[i++] = c
                res[i++] = ']'
            } else {
                res[i++] = c
            }
        }

        return String(res)
    }
}