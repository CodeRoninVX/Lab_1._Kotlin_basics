fun createWindow(width: Int = 800, height: Int = 600, title: String = "Untitled"): String {
    return "Window '$title' [$width x $height]"
}

fun openApp(): String {
    // Використовуємо іменований аргумент, щоб пропустити перші два параметри
    return createWindow(title = "My App")
}