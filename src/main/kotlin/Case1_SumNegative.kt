/**
 * Суммирует отрицательные элементы между максимальным и минимальным элементом массива (исключая сами max и min)
 */
fun sumNegativeBetweenMaxMin(arr: IntArray): Int {
    if (arr.size < 3) return 0
    val max = arr.maxOrNull() ?: return 0
    val min = arr.minOrNull() ?: return 0
    val maxIndex = arr.indexOf(max)
    val minIndex = arr.indexOf(min)
    if (maxIndex == minIndex) return 0
    val from = minOf(maxIndex, minIndex) + 1
    val to = maxOf(maxIndex, minIndex)
    return arr.sliceArray(from until to).filter { it < 0 }.sum()
}

// Для ручной проверки:
fun main() {
    val arr = intArrayOf(1, 10, -2, -4, 5, -6, 3)
    println("Сумма отрицательных между max и min: ${sumNegativeBetweenMaxMin(arr)}")
    // Ожидаемый ответ: -6
}

