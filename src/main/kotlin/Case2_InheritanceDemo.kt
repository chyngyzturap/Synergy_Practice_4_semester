// Базовый класс
open class Animal(val name: String) {
    open fun speak() {
        println("$name издает звук.")
    }
    fun info() {
        println("Это животное по имени $name.")
    }
}

// Производный класс
class Dog(name: String, val breed: String) : Animal(name) {
    override fun speak() {
        println("$name лает! (Порода: $breed)")
    }
    fun fetch() {
        println("$name приносит палку.")
    }
}

fun main() {
    val generic = Animal("Зверь")
    generic.speak()       // Ожидаемый вывод: "Зверь издает звук."
    generic.info()        // Ожидаемый вывод: "Это животное по имени Зверь."

    val dog = Dog("Бобик", "Дворняга")
    dog.speak()           // Ожидаемый вывод: "Бобик лает! (Порода: Дворняга)"
    dog.info()            // Ожидаемый вывод: "Это животное по имени Бобик."
    dog.fetch()           // Ожидаемый вывод: "Бобик приносит палку."
}
