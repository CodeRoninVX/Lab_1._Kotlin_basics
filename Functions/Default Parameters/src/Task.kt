fun greetUser(name: String = "Guest"): String {
    return "Welcome, $name!"
}

fun callGreet(): String {
    // Тепер цей виклик працює, оскільки ми додали значення "Guest" вище
    return greetUser()
}