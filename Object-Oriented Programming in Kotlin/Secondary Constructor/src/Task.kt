class Rectangle(val width: Int, val height: Int) {
    // Вторинний конструктор для створення квадрата
    constructor(size: Int) : this(size, size)
}

fun createSquare(): Int {
    // Тепер цей виклик працює, створюючи Rectangle зі сторонами 5 та 5
    val square = Rectangle(5)
    return square.width * square.height
}