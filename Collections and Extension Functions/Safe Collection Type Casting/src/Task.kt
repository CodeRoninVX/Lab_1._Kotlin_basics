fun getReadOnlyList(): List<String> {
    val list = mutableListOf("A", "B", "C")
    list.add("D")
    // Хоча всередині ми використовували mutable, зовні список виглядатиме як read-only
    return list
}