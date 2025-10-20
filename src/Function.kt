//fun main() {
//    greetPlayer()
//    greetPlayer()
//}
//fun greetPlayer() {
//    println("Добро пожаловать в игру!")
//}

//fun main() {
//    showChatMessage(text = "Привет, рыцарь!")
//    showChatMessage(text = "Враг приближается!")
//}
//
//fun showChatMessage(text: String) {
//    println(text)
//}
//fun main() {
//    showPlayerStats(name = "Aragon", health = 100)
//    showPlayerStats(name = "Legolas", health = 85)
//}
//
//fun showPlayerStats(name: String, health: Int) {
//    println("Игрок: $name | Здоровье: $health HP")
//}

//fun createCharacter(name: String, level: Int = 1, classType: String = "Новичок") {
//    println("Имя: $name | Уровень: $level | Класс: $classType")
//}
//
//fun main() {
//    createCharacter(name = "Арагорн", level = 10, classType = "Рыцарь")
//    createCharacter(name = "Леголас", level = 5)
//    createCharacter(name = "Гэндальф")
//}

//fun createItem(name: String, price: Int, isMagic: Boolean = false) {
//    println("Предмет: $name | Цена: $price${if (isMagic) " (магический)" else ""}")
//}
//
//fun main() {
//    createItem(name = "Меч", price = 50)
//    createItem(price = 200, name = "Зелье")
//    createItem(name = "Посох", isMagic = true, price = 150)
//}

//fun upgradeWeapon(weapon: MutableList<String>) {
//    weapon.add("Улучшение +1")
//}
//
//fun main() {
//    val sword = mutableListOf("Меч")
//    upgradeWeapon(weapon = sword)
//    println(sword)
//}

//fun calculateDamage(baseDamage: Int, multiplier: Double): Int {
//    return (baseDamage * multiplier).toInt()
//}
//
//fun main() {
//    val damage = calculateDamage(baseDamage = 50, multiplier = 1.5)
//    println("Нанесён урон: $damage HP")
//}

//fun showWarning(message: String): Unit {
//    println("ВНИМАНИЕ: $message")
//}
//
//fun main() {
//    showWarning("Низкий уровень здоровья!")
//}

//fun isPlayerAlive(health: Int): Boolean = health > 0
//
//fun main() {
//    println(isPlayerAlive(health = 10))
//    println(isPlayerAlive(health = 0))
//}

//fun attack() {
//    println("Атака по воздуху!")
//}
//
//fun attack(enemy: String) {
//    println("Атакован $enemy!")
//}
//
//fun attack(enemy: String, damage: Int) {
//    println("Атакован $enemy с уроном $damage HP!")
//}
//
//
//fun attack(target: String) {
//    println("Атакован $target!")
//}
//
//fun attack(targetId: Int) {
//    println("Атакован враг с ID $targetId!")
//}
//
//
//fun usePotion(name: String, power: Int) {
//    println("Использовано $name (+$power HP)")
//}
//
//fun usePotion(power: Int, name: String) {
//   println("Использовано $name (+$power MP)")
//}
//
//
//fun sum(a: Int, b: Int): Int {
//    return a + b
//}
//
//fun sum(a: Double, b: Double): Double {
//    return a + b
//}
//
//fun sum(a: Int, b: Int, c: Int): Int {
//    return a + b + c
//}
//
//fun sum(a: Int, b: Double): Double {
//    return a + b
//}
//
//fun sum(a: Double, b: Int): Double {
//    return a + b
//}
//
//fun main() {
//    attack()
//    attack(enemy = "Гоблин")
//    attack(enemy = "Дракон", damage = 50)
//
//    attack(target = "Орк")
//    attack(targetId = 1001)
//
//    usePotion(name = "Лечебное", power = 50)
//    usePotion(power = 30, name = "Магическое")
//
//    val a = sum(a = 1, b = 2)
//    val b = sum(a = 1.5, b = 2.5)
//    val c = sum(a = 1, b = 2, c = 3)
//    val d = sum(a = 2, b = 1.5)
//    val e = sum(a = 1.5, b = 2)
//}

//fun main() {
//    val greet = fun(name: String) {
//        println("Привет, $name!")
//    }
//
//    val sum = fun(x: Int, y: Int): Int = x + y
//
//    greet("Игрок")
//    println(sum(10, 15))
//
//    println(
//        fun(a: Int, b: Int): Int {
//            return a + b
//        }
//            (10, 15)
//    )
//}

//fun main() {
//    val hello = { println("Hello Kotlin") }
//    hello()
//    hello()
//
//    val attack = { enemy: String -> println("Атакован $enemy!") }
//    attack("Гоблин")
//
//    val calculateDamage = { base: Int, multiplier: Double ->
//        (base * multiplier).toInt()
//    }
//    println("Урон: ${calculateDamage(10, 1.5)}")
//
//    val sum1 = fun(x: Int, y: Int): Int {
//        return x + y
//    }
//
//    val sum2 = fun(x: Int, y: Int): Int = x + y
//
//    val sum3 = { x: Int, y: Int -> x + y }
//    val sum4: (Int, Int) -> Int = { x, y -> x + y }
//
//    val numbers = listOf(1, 2, 3)
//    val doubled = numbers.map { it * 2 }
//    println(doubled)
//
//    val numbers2 = listOf(1, 2, 3, 4, 34, 56, 67, 89, 10, 23)
//    val isEven = numbers2.map { it % 2 == 0 }
//    println(isEven)
//
//    val evenNumbers = numbers2.filter { it % 2 == 0 }
//    println(evenNumbers)
//}

//fun applyEffect(effect: (Int) -> Int) {
//    val health = 100
//    println("Новое здоровье: ${effect(health)}!")
//}
//fun main() {
//    applyEffect { it + 20 }
//    applyEffect { it - 50 }
//
//fun onEvent(eventType: String, action: (String) -> Unit) {
//    println("Событие: $eventType")
//    action(eventType)
//}
//
//fun main() {
//    onEvent(eventType = "Дождь") {
//        println("Игрок получает эффект 'Мокрый'")
//    }}}

