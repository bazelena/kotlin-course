package com.lessons.lesson28.homeworks

import java.time.LocalDate
import java.time.LocalTime
import java.time.Period
import kotlin.time.Clock.System
import java.time.*
import java.time.format.DateTimeFormatter
import java.time.temporal.Temporal


// 4

fun formatCustom(date: Temporal): String {
    val formatter = when (date) {
        is Instant ->
            DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss VV")
                .withZone(ZoneOffset.UTC)

        is ZonedDateTime ->
            DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss VV")

        is OffsetDateTime ->
            DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss XXX")

        is LocalDateTime ->
            DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss")

        is LocalDate ->
            DateTimeFormatter.ofPattern("dd.MM.yyyy")

        is OffsetTime ->
            DateTimeFormatter.ofPattern("HH:mm:ss XXX")

        is LocalTime ->
            DateTimeFormatter.ofPattern("HH:mm:ss")

        is YearMonth ->
            DateTimeFormatter.ofPattern("MM.yyyy")

        else -> return date.toString()
    }

    return formatter.format(date)
}

fun formatISO(date: Temporal): String {
    val formatter = when (date) {
        is Instant -> DateTimeFormatter.ISO_INSTANT
        is ZonedDateTime -> DateTimeFormatter.ISO_ZONED_DATE_TIME
        is OffsetDateTime -> DateTimeFormatter.ISO_OFFSET_DATE_TIME
        is LocalDateTime -> DateTimeFormatter.ISO_LOCAL_DATE_TIME
        is LocalDate -> DateTimeFormatter.ISO_LOCAL_DATE
        is OffsetTime -> DateTimeFormatter.ISO_OFFSET_TIME
        is LocalTime -> DateTimeFormatter.ISO_LOCAL_TIME
        else -> return date.toString()
    }

    return formatter.format(date)
}

fun main() {

// 1. Создай текущую метку времени и выведи её на печать (чтобы ещё раз запомнить название этого класса)
    val instant = System.now()
    println("$instant")

// 2. Создай дату своего дня рождения.
    val birthday = LocalDate.of(1983, 8, 25)

// 3. Создай период между датой своего рождения и текущей датой. Выведи на печать количество лет из этого периода.
    val period = Period.between(birthday, LocalDate.now())
    println(period.years)

// 4. Создай функцию, которая принимает тип Temporal и выводит форматированное значение в зависимости от того,
// содержит ли аргумент время и часовой пояс. Temporal - это общий тип для разных классов даты-времени.
// В форматированном значении нужно выводить часы, минуты, секунды и таймзону, если они представлены в переданном объекте.
// Обработай в методе все типы дат, которые знаешь. Реализуй два варианта функции - с собственным форматированием и с форматами из ISO коллекции.
    val dateTimeType: List<Temporal> = listOf(
        instant,
        birthday,
        LocalTime.now(),
        LocalDateTime.now(),
        ZonedDateTime.now(),
        OffsetDateTime.now(),
        OffsetTime.now(),
        Year.now(),
        YearMonth.now()
    ) as List<Temporal>

    println("Своё форматирование")
    dateTimeType.forEach {
        println(formatCustom(it))
    }

    println("ISO форматирование")
    dateTimeType.forEach {
        println(formatISO(it))
    }

// 5. Создай объекты дат и / или времени, которые мы изучили и по очереди передай их в метод созданный выше.
// Не используй в них метод now()
    val dateTimeType1: List<Temporal> = listOf(
        LocalTime.of(16, 30, 45),
        LocalDate.of(2026, 12, 20))

// 6. Создайте функцию identifyGeneration, которая расширяет класс LocalDate и печатает строку, определяющую,
// к какому поколению принадлежит человек родившийся в эту дату: "Бумер" для тех, кто родился с 1946 по 1964 год включительно,
// и "Зумер" для тех, кто родился с 1997 по 2012 год включительно. Если дата рождения не попадает ни в один из этих диапазонов,
// функция должна печатать "Не определено". Для сравнения дат используй методы isAfter(otherDate) и isBefore(otherDate)
// или проверку вхождения в диапазон. Объекты с эталонными датами вынеси в приватные поля файла с методом identifyGeneration.

    val boomerStart = LocalDate.of(1946, 1, 1)
    val boomerEnd = LocalDate.of(1964, 12, 31)

    val zoomerStart = LocalDate.of(1997, 1, 1)
    val zoomerEnd = LocalDate.of(2012, 12, 31)

    fun LocalDate.identifyGeneration() {
        when {
            !isBefore(boomerStart) && !isAfter(boomerEnd) ->
                println("Бумер")

            !isBefore(zoomerStart) && !isAfter(zoomerEnd) ->
                println("Зумер")

            else -> println("Не определено")
        }
    }

    fun main() {
        LocalDate.of(1955, 6, 10).identifyGeneration() // Бумер
        LocalDate.of(2005, 3, 15).identifyGeneration() // Зумер
        LocalDate.of(1983, 8, 25).identifyGeneration() // Не определено
    }

// 7. Создай два объекта даты: 25 февраля 2023 года и 25 февраля 2024 года.
// Создай форматтер, который форматирует дату в месяц и день.
    val date2023 = LocalDate.of(2023, 2, 25)
    val date2024 = LocalDate.of(2024, 2, 25)
    val dateFormatter = DateTimeFormatter.ofPattern("MM-dd")

// 8. Выведи первую отформатированную дату, прибавив к ней 10 дней.
    println(date2023.plusDays(10).format(dateFormatter))

// 9. Выведи вторую отформатированную дату, прибавив к ней 10 дней. Найди отличия
    println(date2024.plusDays(10).format(dateFormatter))

}