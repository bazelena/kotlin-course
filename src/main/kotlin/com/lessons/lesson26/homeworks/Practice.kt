package com.lessons.lesson26.homeworks

import java.io.File

/*
Задание 1: Создание файла или директории

Напишите функцию createFileOrDirectory, которая принимает путь в виде строки и создает файл или директорию
в зависимости от того, заканчивается ли путь на "/".
*/
fun createFileOrDirectory (path: String) {
    val file = File(path)
    if (path.endsWith("/")) {
        file.mkdirs()
    } else {
        file.parentFile.mkdirs()
        file.createNewFile()
    }
}

/*
Задание 2: Создание всех вложенных директорий и файла

Напишите функцию createNestedDirectoriesAndFile, которая принимает путь к файлу, включая несуществующие директории.
Функция должна создать все необходимые директории и файл по указанному пути.
*/
fun createNestedDirectoriesAndFile (path: String) {
    val file = File(path)
    file.parentFile.mkdirs()
    file.createNewFile()
}

/*
Задание 3: Запись данных в файл

Напишите функцию writeDataToFile, которая принимает путь к файлу и объект Map<String, Double>.
Функция должна записать данные из словаря в файл, форматируя их в виде текста разделяя ключи и значения символом =.
*/
fun writeDataToFile (path: String, data: Map<String, Double>) {
    createNestedDirectoriesAndFile(path)
    data.map { "${it.key} = ${it.value}" }
        .joinToString("\n")
        .also { File(path).writeText(it) }
}

/*
Задание 4: Чтение данных из файла и парсинг данных в объект словаря

Напишите функцию readDataFromFileToMap, которая читает данные из файла, где ключи и значения разделены знаком ‘=’,
и возвращает их в виде словаря String, Double.
*/
fun readDataFromFileToMap (path: String): Map<String, Double> {
    val file = File(path)
    val lines = file.readLines()
        return lines.map { it.split("=") }
            .associate { it[0] to it[1].toDouble() }
}

/*
Задание 5: Удаление файла

Напишите функцию deleteFile, которая принимает путь к файлу и ключевую фразу и удаляет файл только в том случае,
если в файле не содержится ключевая фраза
*/

/*
Задание 6: Удаление директории и всех вложенных директорий и файлов

Напишите код, который создаёт файл и все родительские директории в длинном пути,
например "super/very/long/path/to/some/unimportant/file/something.txt", а так же удаляет папку "super" со всем содержимым.
*/

/*
Задание 7: Поиск списка файлов по части имени с преобразованием файлов в их содержимое

Напишите функцию findFilesByPartOfName, которая принимает начальную директорию и часть имени файла.
Функция должна искать все подходящие файлы и возвращать список, содержащий содержимое каждого найденного файла.
*/

/*Задание 8: Копирование файла

Напиши функцию расширения строки copyTo, которая принимает путь - назначение для копирования файла. Функция должна взять из текущей строки путь, проверить что он существует и выполнить копирование в новое расположение, полученное из аргумента функции. Если пути нет - выбросить исключение FileNotFoundException.
 */