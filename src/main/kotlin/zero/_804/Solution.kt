package zero._804

class Solution {

    fun uniqueMorseRepresentations(words: Array<String>): Int {
        val mp = arrayOf(
            ".-",
            "-...",
            "-.-.",
            "-..",
            ".",
            "..-.",
            "--.",
            "....",
            "..",
            ".---",
            "-.-",
            ".-..",
            "--",
            "-.",
            "---",
            ".--.",
            "--.-",
            ".-.",
            "...",
            "-",
            "..-",
            "...-",
            ".--",
            "-..-",
            "-.--",
            "--.."
        )

        val st = mutableSetOf<String>()
        val sb = StringBuilder()

        for (word in words) {
            for (c in word) {
                sb.append(mp[c - 'a'])
            }
            st.add(sb.toString())
            sb.setLength(0)
        }

        return st.size
    }
}