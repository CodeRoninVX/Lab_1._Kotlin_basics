class Worker(val name: String, val hourlyRate: Int) {

    // 1. Блок ініціалізації для перевірки ставки
    init {
        if (hourlyRate <= 0) {
            throw IllegalArgumentException("Hourly rate must be greater than 0")
        }
    }

    // 2. Змінна властивість із кастомним сетером
    var hoursWorked: Int = 0
        set(value) {
            if (value >= 0) {
                field = value
            }
        }

    // 3. Обчислювана властивість із кастомним гетером
    val salary: Int
        get() = hourlyRate * hoursWorked
}