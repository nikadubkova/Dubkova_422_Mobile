import java.time.LocalDate
import java.time.format.DateTimeFormatter

// Структура данных задачи
data class Task(
    val id: Int,
    var title: String,
    var description: String,
    var priority: String,
    var dueDate: String,
    var isCompleted: Boolean,
    var category: String,
    val createdAt: String
)

// Справочники данных
val priorities = listOf("Низкий 🔵", "Средний 🟡", "Высокий 🟠", "Срочный 🔴")
val categories = listOf("Работа", "Личное", "Учеба", "Здоровье", "Финансы")

// Глобальная коллекция задач
val tasks = mutableListOf<Task>()

// Вспомогательные функции
fun generateId(): Int = if (tasks.isEmpty()) 1 else tasks.maxByOrNull { it.id }!!.id + 1

fun getCurrentDate(): String = LocalDate.now().format(DateTimeFormatter.ofPattern("dd.MM.yyyy"))

fun isValidDate(date: String): Boolean {
    return try {
        LocalDate.parse(date, DateTimeFormatter.ofPattern("dd.MM.yyyy"))
        true
    } catch (e: Exception) {
        false
    }
}

// Business Logic Layer - CRUD операции
fun createTask(title: String, description: String, priority: String, dueDate: String, category: String): Task? {
    if (title.isBlank() || !priorities.contains(priority) || !isValidDate(dueDate)) {
        return null
    }

    val task = Task(
        id = generateId(),
        title = title.trim(),
        description = description.trim(),
        priority = priority,
        dueDate = dueDate,
        isCompleted = false,
        category = category,
        createdAt = getCurrentDate()
    )

    tasks.add(task)
    return task
}

fun getAllTasks(): List<Task> = tasks.toList()

fun getTaskById(id: Int): Task? = tasks.find { it.id == id }

fun updateTask(id: Int, title: String? = null, description: String? = null,
               priority: String? = null, dueDate: String? = null, category: String? = null): Boolean {
    val task = getTaskById(id) ?: return false
    if (task.isCompleted) return false

    title?.let { if (it.isNotBlank()) task.title = it.trim() }
    description?.let { task.description = it.trim() }
    priority?.let { if (priorities.contains(it)) task.priority = it }
    dueDate?.let { if (isValidDate(it)) task.dueDate = it }
    category?.let { task.category = it }

    return true
}

fun deleteTask(id: Int): Boolean {
    val task = getTaskById(id) ?: return false
    return tasks.remove(task)
}

fun markTaskCompleted(id: Int): Boolean {
    val task = getTaskById(id) ?: return false
    task.isCompleted = true
    return true
}

// Business Logic Layer - Поиск и фильтрация
fun searchTasks(query: String): List<Task> = tasks.filter {
    it.title.contains(query, ignoreCase = true) || it.description.contains(query, ignoreCase = true)
}

fun filterTasksByStatus(completed: Boolean? = null): List<Task> = when (completed) {
    true -> tasks.filter { it.isCompleted }
    false -> tasks.filter { !it.isCompleted }
    null -> tasks
}

fun filterTasksByCategory(category: String): List<Task> = tasks.filter { it.category == category }

fun filterTasksByPriority(priority: String): List<Task> = tasks.filter { it.priority == priority }

fun getOverdueTasks(): List<Task> {
    val currentDate = LocalDate.now()
    return tasks.filter {
        !it.isCompleted && LocalDate.parse(it.dueDate, DateTimeFormatter.ofPattern("dd.MM.yyyy")).isBefore(currentDate)
    }
}

// Business Logic Layer - Аналитика
fun getTaskStatistics(): Map<String, Int> {
    val total = tasks.size
    val completed = tasks.count { it.isCompleted }
    val active = total - completed
    val percentage = if (total > 0) (completed * 100) / total else 0

    return mapOf(
        "total" to total,
        "completed" to completed,
        "active" to active,
        "percentage" to percentage
    )
}

fun getPriorityDistribution(): Map<String, Int> =
    priorities.associateWith { priority -> tasks.count { it.priority == priority } }

fun getCategoryDistribution(): Map<String, Int> =
    categories.associateWith { category -> tasks.count { it.category == category } }

// Presentation Layer - Форматирование вывода
fun formatTaskForDisplay(task: Task): String {
    val status = if (task.isCompleted) "✅ Выполнено" else "⏳ Активно"
    val overdue = if (!task.isCompleted && LocalDate.parse(task.dueDate, DateTimeFormatter.ofPattern("dd.MM.yyyy")).isBefore(LocalDate.now())) "❗ ПРОСРОЧЕНА" else ""

    return """
        |ID: ${task.id} $overdue
        |📌 ${task.title}
        |📝 ${task.description}
        |🏷️ Категория: ${task.category}
        |${task.priority} Приоритет
        |📅 Создана: ${task.createdAt} | Выполнить до: ${task.dueDate}
        |$status
        |${"-".repeat(50)}
    """.trimMargin()
}

fun displayTasks(taskList: List<Task>) {
    if (taskList.isEmpty()) {
        println("Задачи не найдены")
        return
    }

    taskList.forEach { task ->
        println(formatTaskForDisplay(task))
    }
}

// Presentation Layer - Главное меню
fun showMainMenu() {
    println("\n" + "=".repeat(60))
    println("           🎯 TASKMASTER - Система управления задачами")
    println("=".repeat(60))
    println("1. 📋 Просмотреть все задачи")
    println("2. ➕ Добавить новую задачу")
    println("3. ✏️ Редактировать задачу")
    println("4. 🗑️ Удалить задачу")
    println("5. ✅ Отметить задачу выполненной")
    println("6. 🔍 Поиск задач")
    println("7. 📊 Статистика")
    println("8. 🚪 Выход")
    println("=".repeat(60))
    print("Выберите действие (1-8): ")
}

// Presentation Layer - Обработка ввода
fun readNonEmptyString(prompt: String): String {
    while (true) {
        print(prompt)
        val input = readLine()?.trim()
        if (!input.isNullOrEmpty()) return input
        println("❌ Это поле не может быть пустым. Попробуйте снова.")
    }
}

fun readPriority(): String {
    println("\nДоступные приоритеты:")
    priorities.forEachIndexed { index, priority ->
        println("${index + 1}. $priority")
    }

    while (true) {
        print("Выберите приоритет (1-${priorities.size}): ")
        val input = readLine()?.toIntOrNull()
        if (input != null && input in 1..priorities.size) {
            return priorities[input - 1]
        }
        println("❌ Неверный выбор. Попробуйте снова.")
    }
}

fun readCategory(): String {
    println("\nДоступные категории:")
    categories.forEachIndexed { index, category ->
        println("${index + 1}. $category")
    }
    println("${categories.size + 1}. 📂 Ввести свою категорию")

    while (true) {
        print("Выберите категорию (1-${categories.size + 1}): ")
        val input = readLine()?.toIntOrNull()
        when {
            input == null -> println("❌ Неверный ввод. Попробуйте снова.")
            input in 1..categories.size -> return categories[input - 1]
            input == categories.size + 1 -> return readNonEmptyString("Введите название категории: ")
            else -> println("❌ Неверный выбор. Попробуйте снова.")
        }
    }
}

fun readDate(): String {
    while (true) {
        print("Введите дату выполнения (дд.мм.гггг): ")
        val input = readLine()?.trim()
        if (input != null && isValidDate(input)) return input
        println("❌ Неверный формат даты. Используйте дд.мм.гггг")
    }
}


fun main() {
    println("Добро пожаловать в TaskMaster!")

    createTask("Завершить проект", "Завершить работу над проектом по Kotlin", "Высокий 🟠", "25.12.2024", "Учеба")
    createTask("Купить продукты", "Молоко, хлеб, фрукты", "Средний 🟡", "20.12.2024", "Личное")

    var running = true
    while (running) {
        showMainMenu()

        when (readLine()?.trim()) {
            "1" -> {
                println("\n📋 ВСЕ ЗАДАЧИ:")
                displayTasks(getAllTasks())
            }
            "2" -> {
                println("\n➕ ДОБАВЛЕНИЕ НОВОЙ ЗАДАЧИ")
                val title = readNonEmptyString("Введите название задачи: ")
                val description = readNonEmptyString("Введите описание задачи: ")
                val priority = readPriority()
                val category = readCategory()
                val dueDate = readDate()

                val task = createTask(title, description, priority, dueDate, category)
                if (task != null) {
                    println("✅ Задача успешно создана!")
                    println(formatTaskForDisplay(task))
                } else {
                    println("❌ Ошибка при создании задачи. Проверьте введенные данные.")
                }
            }
            "3" -> {
                println("\n✏️ РЕДАКТИРОВАНИЕ ЗАДАЧИ")
                print("Введите ID задачи для редактирования: ")
                val id = readLine()?.toIntOrNull()

                if (id == null) {
                    println("❌ Неверный ID")
                    continue
                }

                val task = getTaskById(id)
                if (task == null) {
                    println("❌ Задача с ID $id не найдена")
                    continue
                }

                if (task.isCompleted) {
                    println("❌ Нельзя редактировать выполненную задачу")
                    continue
                }

                println("Текущие данные задачи:")
                println(formatTaskForDisplay(task))

                println("Оставьте поле пустым, чтобы не изменять значение")
                val newTitle = readNonEmptyString("Новое название: ").takeIf { it.isNotBlank() }
                val newDescription = readNonEmptyString("Новое описание: ").takeIf { it.isNotBlank() }

                println("Хотите изменить приоритет? (y/n)")
                val newPriority = if (readLine()?.equals("y", ignoreCase = true) == true) readPriority() else null

                println("Хотите изменить категорию? (y/n)")
                val newCategory = if (readLine()?.equals("y", ignoreCase = true) == true) readCategory() else null

                println("Хотите изменить дату выполнения? (y/n)")
                val newDueDate = if (readLine()?.equals("y", ignoreCase = true) == true) readDate() else null

                if (updateTask(id, newTitle, newDescription, newPriority, newDueDate, newCategory)) {
                    println("✅ Задача успешно обновлена!")
                } else {
                    println("❌ Ошибка при обновлении задачи")
                }
            }
            "4" -> {
                println("\n🗑️ УДАЛЕНИЕ ЗАДАЧИ")
                print("Введите ID задачи для удаления: ")
                val id = readLine()?.toIntOrNull()

                if (id == null) {
                    println("❌ Неверный ID")
                    continue
                }

                val task = getTaskById(id)
                if (task == null) {
                    println("❌ Задача с ID $id не найдена")
                    continue
                }

                println("Вы действительно хотите удалить задачу?")
                println(formatTaskForDisplay(task))
                print("Подтвердите удаление (y/n): ")

                if (readLine()?.equals("y", ignoreCase = true) == true) {
                    if (deleteTask(id)) {
                        println("✅ Задача успешно удалена!")
                    } else {
                        println("❌ Ошибка при удалении задачи")
                    }
                } else {
                    println("❌ Удаление отменено")
                }
            }
            "5" -> {
                println("\n✅ ОТМЕТКА ЗАДАЧИ ВЫПОЛНЕННОЙ")
                print("Введите ID задачи: ")
                val id = readLine()?.toIntOrNull()

                if (id == null) {
                    println("❌ Неверный ID")
                    continue
                }

                if (markTaskCompleted(id)) {
                    println("✅ Задача отмечена как выполненная!")
                } else {
                    println("❌ Задача не найдена или уже выполнена")
                }
            }
            "6" -> {
                println("\n🔍 ПОИСК ЗАДАЧ")
                println("1. Поиск по тексту")
                println("2. Просроченные задачи")
                println("3. Задачи по категории")
                println("4. Задачи по приоритету")
                print("Выберите тип поиска (1-4): ")

                when (readLine()?.trim()) {
                    "1" -> {
                        val query = readNonEmptyString("Введите текст для поиска: ")
                        val results = searchTasks(query)
                        println("\n🔍 РЕЗУЛЬТАТЫ ПОИСКА:")
                        displayTasks(results)
                    }
                    "2" -> {
                        val results = getOverdueTasks()
                        println("\n❗ ПРОСРОЧЕННЫЕ ЗАДАЧИ:")
                        displayTasks(results)
                    }
                    "3" -> {
                        val category = readCategory()
                        val results = filterTasksByCategory(category)
                        println("\n📂 ЗАДАЧИ В КАТЕГОРИИ '$category':")
                        displayTasks(results)
                    }
                    "4" -> {
                        val priority = readPriority()
                        val results = filterTasksByPriority(priority)
                        println("\n🎯 ЗАДАЧИ С ПРИОРИТЕТОМ '$priority':")
                        displayTasks(results)
                    }
                    else -> println("❌ Неверный выбор")
                }
            }
            "7" -> {
                println("\n📊 СТАТИСТИКА")
                val stats = getTaskStatistics()
                println("📈 Общая статистика:")
                println("   Всего задач: ${stats["total"]}")
                println("   Выполнено: ${stats["completed"]}")
                println("   Активных: ${stats["active"]}")
                println("   Процент выполнения: ${stats["percentage"]}%")

                println("\n🎯 Распределение по приоритетам:")
                getPriorityDistribution().forEach { (priority, count) ->
                    println("   $priority: $count задач")
                }

                println("\n📂 Распределение по категориям:")
                getCategoryDistribution().forEach { (category, count) ->
                    println("   $category: $count задач")
                }

                val overdueCount = getOverdueTasks().size
                println("❗ Просроченных задач: $overdueCount")
            }
            "8" -> {
                println("👋 До свидания!")
                running = false
            }
            else -> println("❌ Неверный выбор. Попробуйте снова.")
        }

        if (running) {
            println("\nНажмите Enter для продолжения...")
            readLine()
        }
    }
}