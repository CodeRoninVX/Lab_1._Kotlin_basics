fun List<Int>.sumOdd(): Int {
    var sum = 0
    for (item in this) {
        // Перевіряємо, чи є число непарним
        if (item % 2 != 0) {
            sum += item
        }
    }
    return sum
}