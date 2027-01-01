package zero._1299

class Solution {

    fun replaceElements(arr: IntArray): IntArray {
        var mx = arr[arr.size - 1]
        for (i in arr.size - 2 downTo 0) {
            val tmp = arr[i]
            arr[i] = mx
            mx = Math.max(mx, tmp)
        }

        arr[arr.size - 1] = -1
        return arr
    }
}