package com.lessons.lesson26.homeworks

import java.io.File
import javax.xml.xpath.XPath

/*
Задача 1

Создайте текстовый файл workspace/task1/example.txt. Запишите в него строку "Hello, Kotlin!",
а затем проверьте, существует ли файл. Реши задачу с использованием scope функции без создания переменной.
 */
fun ex1() {
    with(receiver = File("workspace/task1/example.txt")) {
        this.parentFile.mkdirs()
        createNewFile()
        writeText("Hello, Kotlin!")
        if (exists()) {
            println("Файл успешно создан")
        } else {
            println("Не удалось создать файл")
        }
    }
}

/*
Задача 2

Создайте директорию workspace/task2/testDir.
Проверьте, является ли она директорией, и выведите её абсолютный путь.
 */
fun ex2() {
    with(receiver = File("workspace/task2/testDir")) {
        mkdirs()
        if (isDirectory) {
            println(absolutePath)
        } else {
            println("Это не директория")
        }
    }
}

/*
Задача 3

Создайте директорию workspace/task3/structure. Внутри директории structure создайте папку myDir
с двумя вложенными поддиректориями subDir1 и subDir2. Проверьте, что myDir действительно содержит эти поддиректории.
Используй scope функции для минимизации создания переменных, а так же метод file.resolve("myDir")
для создания нового объекта File путём добавления к существующему пути ещё одной секции.
И так же для других директорий.
 */
fun ex3() {
    with(receiver = File("workspace/task3/structure")) {
        mkdirs()
        resolve(relative = "myDir").apply {
            mkdirs()
            if (resolve(relative = "subDir1").apply { mkdirs() }.isDirectory &&
                resolve(relative = "subDir1").apply { mkdirs() }.isDirectory
                )
            {
                println("Директория myDir содержит директории subDir1 и subDir2")
            } else {
                println("Директория myDir не содержит директории subDir1 и subDir2")
            }
        }
    }
}

/*
Задача 4

Создайте директорию workspace/task4/temp. Внутри директории temp создайте несколько вложенных файлов и директорий.
Удалите директорию workspace/task4 со всем содержимым
 */
fun ex4() {
    File("workspace/task4/temp").apply {
        mkdirs()
        resolve(relative = "file1.txt").writeText("Файл1")
        resolve(relative = "dir1").apply {
            mkdirs()
            resolve(relative = "file2.txt").writeText("Файл2")
            resolve(relative = "dir2").mkdirs()
        }
    }
}

/*
Задача 5

Создайте файл workspace/task5/config/config.txt. Запишите в него список параметров (в формате ключ=значение),
а затем прочитайте файл и выведите только значения.
 */
fun ex5() {
    with(File("workspace/task5/config/config.txt")) {
        parentFile.mkdirs()
        createNewFile()
        listOf("param 1 = true", "param 2 = false").also {
            writeText(it.joinToString("\n"))
        }
        readLines().map {
            it.split("=")
                .getOrNull(1)
                ?.trim() ?: ""
        }.also {
            println(it.joinToString())
        }
    }
}

/*
Задача 6

Пройди по всем вложенным директориям workspace и выведи в консоль сначала пути директорий, а потом пути файлов
 */
fun ex6() {
    with(File("workspace")) {
        println("директории:")
        walk().filter { it.isDirectory }.forEach { println(it.path) }
        println("Файлы:")
        walk().filter { it.isFile }.forEach { println(it.path) }
    }
}

/*
Задача 7

Создайте директорию workspace/task7/docs. Проверь, есть ли файл с именем readme.md.
Если файла нет, создайте его и запишите текст "This is a README file.". Проверьте текст в файле.
 */
fun ex7() {
    val phrase = "This is a README file."
    File("workspace/task7/docs/readme.md").apply {
        parentFile?.mkdirs()
        if (!this.exists()) {
            createNewFile()
            writeText(phrase)
        }
        check(readText() == phrase)
    }
}




