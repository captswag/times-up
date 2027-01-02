package zero._1436

class Solution {

    fun destCity(paths: List<List<String>>): String {
        val st = mutableSetOf<String>()
        for (p in paths) {
            st.add(p[0])
        }

        for (p in paths) {
            if (p[1] !in st) {
                return p[1]
            }
        }

        return ""
    }
}