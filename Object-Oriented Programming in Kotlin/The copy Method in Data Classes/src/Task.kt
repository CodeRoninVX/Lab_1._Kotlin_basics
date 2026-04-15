data class Book(val title: String, val author: String, val price: Int)

fun applyDiscount(book: Book): Book {
    // Створюємо копію об'єкта, змінюючи лише значення ціни
    return book.copy(price = 150)
}