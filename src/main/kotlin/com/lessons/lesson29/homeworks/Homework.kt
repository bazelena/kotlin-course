package com.lessons.lesson29.homeworks

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import java.io.File

/* 1. Создай дата класс сотрудника компании Employee, содержащий:
    - имя
    - статус трудоустройства (булево)
    - дата рождения (строка)
    - должность CharacterTypes
    - список подчинённых с типом Employee
*/
data class Employee(
    val name: String,
    val isEmployed: Boolean,
    val birthDate: String,
    val position: CharacterTypes,
    val subordinates: List<Employee> = emptyList()
)
enum class CharacterTypes {
    CTO,
    UX_UI,
    CRM, // Customer Relationship Manager
    FRONTEND_DEV,
    TEAM_LEAD,
    BACKEND_DEV,
    PM,
    SYSADMIN,
    QA
}

/* 2. Создай объекты рабочей группы так, чтобы у CTO был PM и CRM, у PM было два тим-лида (на фронт и бэк)
и у каждого было по группе сотрудников подходящего для его стека профиля.
 */
val frontendTeamLead = Employee(
    name = "Elena",
    isEmployed = true,
    birthDate = "1983-08-05",
    position = CharacterTypes.TEAM_LEAD,
    subordinates = listOf(
        Employee(
            name = "Viktoria",
            isEmployed = true,
            birthDate = "1995-05-05",
            position = CharacterTypes.UX_UI
        ),
        Employee(
            name = "Kirill",
            isEmployed = true,
            birthDate = "2003-03-20",
            position = CharacterTypes.FRONTEND_DEV
        ),
        Employee(
            name = "Marina",
            isEmployed = true,
            birthDate = "1995-09-05",
            position = CharacterTypes.QA
        )
    )
)
val backendTeamLead = Employee(
    name = "Pavel",
    isEmployed = true,
    birthDate = "1990-03-13",
    position = CharacterTypes.TEAM_LEAD,
    subordinates = listOf(
        Employee(
            name = "Andrey",
            isEmployed = true,
            birthDate = "1995-04-05",
            position = CharacterTypes.BACKEND_DEV
        ),
        Employee(
            name = "Ivan",
            isEmployed = true,
            birthDate = "1980-12-25",
            position = CharacterTypes.BACKEND_DEV
        ),
        Employee(
            name = "Maria",
            isEmployed = true,
            birthDate = "2001-06-26",
            position = CharacterTypes.QA
        ),
        Employee(
            name = "Artem",
            isEmployed = true,
            birthDate = "2000-09-20",
            position = CharacterTypes.SYSADMIN
        )
    )
)
val pm = Employee(
    name = "Dima",
    isEmployed = true,
    birthDate = "1987-01-17",
    position = CharacterTypes.PM,
    subordinates = listOf(frontendTeamLead, backendTeamLead)
)
val crm = Employee(
    name = "Denis",
    isEmployed = true,
    birthDate = "1978-05-10",
    position = CharacterTypes.CRM
)
val cto = Employee(
    name = "Sveta",
    isEmployed = true,
    birthDate = "1988-06-26",
    position = CharacterTypes.CTO,
    subordinates = listOf(pm, crm)
)

/* 3. Создай функцию в которой:
    - сериализуй CTO в текст с настройкой prettyPrinting
    - текст запиши в файл в корне проекта.
*/
fun ex3() {
    val gson = GsonBuilder().setPrettyPrinting().create()
    gson.toJson(cto).also {
        File("structure.json").writeText(it)
    }
}

/* 4. Создай функцию в которой:
    - прочитай текст из файла
    - десериализуй его в объект класса Employee
    - распечатай в консоль
 */
fun ex4() {
    val gson = Gson()
    val json = File("structure.json").readText()
    val cto = gson.fromJson(json, Employee::class.java)
    println(cto)
}