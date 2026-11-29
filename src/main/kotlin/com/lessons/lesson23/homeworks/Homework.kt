package com.lessons.lesson23.homeworks

/* 1. Создай функцию, которая принимает список чисел и возвращает среднее арифметическое всех чётных чисел
этого списка. С помощью require проверь, что список не пустой.
*/
fun example01(list: List<Int>): Double {
    require(list.isNotEmpty())
    return list.filter { it % 2 == 0 }
        .average()
}

// fun main() {

// 1. Создай аналогичную анонимную функцию.
        val e1 = fun (list: List<Int>): Double {
        require(list.isNotEmpty())
        return list.filter { it % 2 == 0 }
            .average()
    }
// 2. Создай аналогичное лямбда выражение с указанием типа.
        val e2: (List<Int>) -> Double = { list ->
        require(list.isNotEmpty())
        list.filter { it % 2 == 0 }
            .average()
    }
// 3. Создай лямбда выражение без указания типа.
    val e3 = { list: List<Int> ->
        require(list.isNotEmpty())
        list.filter { it % 2 == 0 }
            .average()
    }
// 4. Проверь, что лямбда выражение работает правильно с помощью нескольких наборов данных
//    (в том числе пустого).
    val list1 = listOf<Int>()
    val list2 = listOf(1)
    val list3 = listOf(1, 2, 3, 4, 5, 6)
    // println(e1(list3))
//}

/* 2. Создай функцию, которая принимает большое число и возвращает сумму цифр этого числа.
Сделай проверку, что входящее число больше нуля.
Подсказка: для парсинга символа в число можно использовать функцию digitToInt()
*/
fun bigNumber(number: Long): Int {
    require(number > 0) { "Число должно быть больше нуля" }
    return "$number".sumOf { it.digitToInt() }
}

//fun main() {

// 1. Создай аналогичную анонимную функцию.
    val b1 = fun (number: Long): Int {
        require(number > 0) { "Число должно быть больше нуля" }
        return "$number".sumOf { it.digitToInt() }
    }
// 2. Создай аналогичное лямбда выражение с указанием типа.
    val b2: (Long) -> Int = { number ->
        require(number > 0) { "Число должно быть больше нуля" }
        "$number".sumOf { it.digitToInt() }
    }
// 3. Создай лямбда выражение без указания типа.
    val b3 = { number: Long ->
        require(number > 0) { "Число должно быть больше нуля" }
        "$number".sumOf { it.digitToInt() }
    }
// 4. Проверь, что лямбда выражение работает правильно с помощью нескольких наборов данных.
//}


/* 3. Создай функцию-расширение списка чисел, которая будет возвращать множество дубликатов чисел
(встречающихся в списке более одного раза).
*/
fun List<Int>.duplicates(): Set<Int> {
    return toSet().associate { element ->
        element to this.count { it == element }
    }.filter { it.value > 1 }
        .keys
}
// 1. Создай аналогичную анонимную функцию.
fun main () {
    val d1 = fun List<Int>.(): Set<Int> {
        return toSet().associate { element ->
            element to this.count { it == element }
        }.filter { it.value > 1 }
            .keys
    }
// 2. Создай аналогичное лямбда выражение с указанием типа.
    val d2: List<Int>.() -> Set<Int> = {
        toSet().associate { element ->
            element to this.count { it == element }
        }.filter { it.value > 1 }
            .keys
    }
// 3. Проверь, что лямбда выражение работает правильно с помощью нескольких наборов данных.
    val d3 = listOf(0, 1, 2, 4, 2, 5)
    println(d3.d2())
}