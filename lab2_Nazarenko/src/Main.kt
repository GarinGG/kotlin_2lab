// зад 3
//fun main() {
//    println("Hello world!")
//}
//
// зад 4
//fun main() {
//    print("Введите первое число: ")
//    val number1 = readln().toInt()
//    print("Введите второе число: ")
//    val number2 = readln().toInt()
//
//    if (number1 > number2) {
//        println("Число $number1 больше чем число $number2")
//    } else {
//        println("Число $number2 больше чем число $number1")
//    }
//
//    val max = if (number1 > number2) number1 else number2
//    println("Максимальное число - $max")
//}
//
//fun main() {
//    val age = readln().toInt()
//    val status = if (age >= 18) "Взрослый" else "Ребёнок"
//    println(status)
//}
//
//fun main() {
//    print("Введите ваш уровень: ")
//    val level = readln().toInt()
//    print("У вас есть VIP-статус? (true/false): ")
//    val hasVIP = readln().toBoolean()
//
//    if ((level >= 30 && hasVIP) || level >= 50) {
//        println("Доступ разрешен!")
//    } else {
//        println("Доступ запрещен!")
//    }
//}
//
// зад 5
//fun main() {
//    val numbers = 1..100
//    val symbol = 'a'..'z'
//}
//
//fun main() {
//    print("Введите ваш уровень: ")
//    val level = readln().toInt()
//
//    if (level in 1..50) {
//        println("Уровень $level соответствует требованиям! Вы можете зайти в данж!")
//    } else {
//        println("Высокий уровень! Вход запрещён!")
//    }
//}
//
// зад 6
//fun main() {
//    print("Введите порядковый номер месяца (1-12): ")
//    val index = readln().toInt()
//    var month = ""
//
//    if (index == 1) {
//        month = "Январь"
//    } else if (index == 2) {
//        month = "Февраль"
//    } else if (index == 3) {
//        month = "Март"
//    } else if (index == 4) {
//        month = "Апрель"
//    } else if (index == 5) {
//        month = "Май"
//    } else if (index == 6) {
//        month = "Июнь"
//    } else if (index == 7) {
//        month = "Июль"
//    } else if (index == 8) {
//        month = "Август"
//    } else if (index == 9) {
//        month = "Сентябрь"
//    } else if (index == 10) {
//        month = "Октябрь"
//    } else if (index == 11) {
//        month = "Ноябрь"
//    } else if (index == 12) {
//        month = "Декабрь"
//    }
//
//    if (index in 1..12) {
//        println("Вы ввели порядковый номер $index, ему соответствует месяц $month.")
//    }
//}
//
//fun main() {
//    print("Введите порядковый номер месяца (1-12): ")
//    val index = readln().toInt()
//
//    val month = when (index) {
//        1 -> "Январь"
//        2 -> "Февраль"
//        3 -> "Март"
//        4 -> "Апрель"
//        5 -> "Май"
//        6 -> "Июнь"
//        7 -> "Июль"
//        8 -> "Август"
//        9 -> "Сентябрь"
//        10 -> "Октябрь"
//        11 -> "Ноябрь"
//        12 -> "Декабрь"
//        else -> "некорректный номер"
//    }
//
//    if (index in 1..12) {
//        println("Вы ввели порядковый номер $index, ему соответствует месяц $month.")
//    } else {
//        println("Ошибка: месяц с номером $index не существует!")
//    }
//}
//
// зад 7
//fun main() {
//    println("Начинаем ритуал защиты!")
//    repeat(5) {
//        println("Заклинание защиты активировано!")
//    }
//    println("Замок защищен!")
//}
//
//fun main() {
//    println("Начинаем ритуал защиты!")
//    var index = 0
//    repeat(5) {
//        println("Заклинание защиты активировано! (Шаг ${index + 1})")
//        index++
//    }
//    println("Замок защищен!")
//}
//
//fun main() {
//    println("Начинаем ритуал защиты!")
//    repeat(5) { index ->
//        println("Заклинание защиты активировано! (Шаг ${index + 1})")
//    }
//    println("Замок защищен!")
//}
//
//fun main() {
//    println("Начинаем ритуал защиты!")
//    repeat(5) { index ->
//        if (index == 2) {
//            println("Пропускаем шаг ${index + 1} из-за магического вмешательства!")
//            return@repeat
//        }
//        println("Заклинание защиты активировано! (Шаг ${index + 1})")
//    }
//    println("Замок защищен!")
//}
//
// зад 8
//fun main() {
//    val months = listOf("Python", "Kotlin", "C#", "C++", "Java")
//    println(months[0])
//    println(months.size)
//    println("Kotlin" in months)
//}
//
//fun main() {
//    val daysInMonth = listOf(31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31)
//    print("Введите номер месяца (1–12): ")
//    val input = readln().toInt()
//
//    if (input in 1..12) {
//        val days = daysInMonth[input - 1]
//        println("В этом месяце $days дней.")
//    } else {
//        println("Некорректный номер месяца.")
//    }
//}
//
// зад 9
//fun main() {
//    val lowerCaseLetter: Char = 'a'
//    val upperCaseLetter: Char = 'Q'
//    val number: Char = '1'
//    val space: Char = ' '
//    val dollar: Char = '$'
//}
//
//fun main() {
//    val ch = '\u0040'
//    println(ch)
//}
//
//fun main() {
//    val ch = 'a'
//    println(ch.code)
//    val num = 97
//    println(num.toChar())
//}
//
//fun main() {
//    val ch: Char = readln().first()
//}
//
//fun main() {
//    val ch1 = 'b'
//    val ch2 = ch1 + 1
//    val ch3 = ch2 - 2
//}
//
//fun main() {
//    var ch = 'A'
//    ch += 10
//    println(ch)
//    println(++ch)
//    println(++ch)
//    println(--ch)
//}
//
//fun main() {
//    println('a' < 'c')
//    println('x' >= 'z')
//    println('D' == 'D')
//    println('Q' != 'q')
//    println('A' < 'a')
//}
//
//fun main() {
//    val one = '1'
//    val isDigit = one.isDigit()
//    val isLetter = one.isLetter()
//    val capital = 'A'
//    val small = 'e'
//    val isLetterOrDigit = capital.isLetterOrDigit()
//    val isUpperCase = capital.isUpperCase()
//    val isLowerCase = capital.isLowerCase()
//    val capitalEString = small.uppercase()
//    val capitalE = small.uppercaseChar()
//}

//самостоятельные задания
//
//import java.util.Scanner
//
//fun main() {
//    val scanner = Scanner(System.`in`)
//
//    // Задание 1
//    println("Введите ваш уровень:")
//    val level = scanner.nextInt()
//    var bonus = 0
//    var status = ""
//    if (level < 10) {
//        status = "Новичок"
//        bonus = 10
//    } else if (level >= 10 && level < 50) {
//        status = "Опытный"
//        bonus = 30
//    } else {
//        status = "Легенда"
//        bonus = 100
//    }
//    println("Ваш статус: $status. Вы получаете бонус: +$bonus HP")
//
//    // Задание 2
//    println("Введите ваш возраст:")
//    val age = scanner.nextInt()
//    if (age < 12) {
//        println("Вы ребёнок")
//    } else if (age >= 12 && age <= 17) {
//        println("Вы подросток")
//    } else {
//        println("Вы взрослый")
//    }
//
//    // Задание 3
//    println("Введите число от 1 до 100:")
//    val number = scanner.nextInt()
//    if (number in 10..50) {
//        println("Число входит в диапазон от 10 до 50")
//    } else {
//        println("Число не входит в диапазон от 10 до 50")
//    }
//
//    // Задание 4
//    println("Введите один символ:")
//    val symbol = scanner.next()[0]
//    when {
//        symbol in '0'..'9' -> println("Это цифра")
//        symbol in 'a'..'z' -> println("Это буква латинского алфавита")
//        symbol == ' ' -> println("Это пробел")
//        else -> println("Это спецсимвол")
//    }
//
//    // Задание 5
//    var count = 1
//    repeat(10) {
//        println("5 x $count = ${5 * count}")
//        count++
//    }
//
//    // Задание 6
//    val films = listOf("Терминатор", "Аватар", "Матрица", "Интерстеллар", "Начало")
//    for (film in films) {
//        println(film)
//        println("Длина названия: ${film.length}")
//    }
//
//    // Задание 7
//    scanner.nextLine()
//    println("Как вас зовут?")
//    val name = scanner.nextLine()
//    println("Сколько вам лет?")
//    val age2 = scanner.nextInt()
//    scanner.nextLine()
//    println("Какой ваш любимый цвет?")
//    val color = scanner.nextLine()
//    println("Привет, $name! Тебе $age2 год, и ты любишь $color.")
//}





