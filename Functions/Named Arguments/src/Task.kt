fun formatDate(day: Int, month: String, year: Int): String {
    return "$day $month $year"
}

fun callFormatDate(): String {
    // Викликаємо функцію, явно вказуючи імена параметрів у довільному порядку
    return formatDate(year = 2026, month = "April", day = 15)
}