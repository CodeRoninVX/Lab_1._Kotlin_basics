// 1. Single-expression функція з параметрами за замовчуванням
fun formatUser(login: String, domain: String = "example.com", isActive: Boolean = true) =
    "[$login@$domain] - Active: $isActive"

fun testUser(): String {
    // 2. Виклик з іменованим аргументом, пропускаючи domain
    return formatUser("admin", isActive = false)
}