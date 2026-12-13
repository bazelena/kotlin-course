package com.lessons.lesson27.homeworks

/*
Задание 1

- Создай Enum со статусами прохождения теста (passed, broken, failed).
- Создай Enum с типами жилой недвижимости для сайта аренды,
  включая человеко понятные названия этих типов.
- Создай Enum с планетами солнечной системы, включая расстояние до солнца
  в астрономических единицах и вес планеты.
 */

enum class StatusTest {
    PASSED,
    BROKEN,
    FAILED;
}

enum class ResidentialType(val displayName: String) {
    APARTMENT("Квартира"),
    STUDIO("Студия"),
    ROOM("Комната"),
    COTTAGE("Коттедж"),
    HOUSE("Дом"),
    TOWNHOUSE("Таунхаус")
}

enum class Planet(
    val distanceFromSunAu: Double,
    val massKg: Double
) {
    MERCURY(0.39, 3.301e23),
    VENUS(0.72, 4.867e24),
    EARTH(1.00, 5.972e24),
    MARS(1.52, 6.417e23),
    JUPITER(5.20, 1.898e27),
    SATURN(9.58, 5.683e26),
    URANUS(19.22, 8.681e25),
    NEPTUNE(30.05, 1.024e26)
}

/*
Задание 2
Создай функцию, которая выводит на печать человекочитаемые названия типов недвижимости
в порядке возрастания длины названия enum.
*/
fun printResidentialType() {
    println(
        ResidentialType.entries
            .sortedBy { it.displayName.length }
            .map { it.displayName }
    )
}

/*
Задание 3
Создай функцию, которая принимает лямбду без аргументов и возвращаемого значения
и возвращает Enum со статусом прохождения теста в зависимости от того как выполнится принятая лямбда:
    - если без исключений - PASSED
    - если будет AssertionError - FAILED
    - прочие исключения - BROKEN
 */
fun test(fnc: () -> Unit): StatusTest {
    return try {
        fnc()
        StatusTest.PASSED
    } catch (e: AssertionError) {
        StatusTest.FAILED
    } catch (e: Throwable) {
        StatusTest.BROKEN
    }
}

/*
Задание 4
Создай функцию, которая принимает лямбду и возвращает enum планеты. Лямбда должна принимать планету и возвращать булево значение.
Лямбда здесь выступает в качестве фильтра, который должен отфильтровать список всех планет по какому-либо признаку (расстояние или вес).
Вернуть нужно первый элемент из отфильтрованного списка или выкинуть исключение если список пустой.
 */
fun ex4(fnc: (Planet) -> Boolean): Planet {
    return Planet.entries
        .firstOrNull(fnc)
        ?: throw RuntimeException("Подходящей планеты не найдено")
}