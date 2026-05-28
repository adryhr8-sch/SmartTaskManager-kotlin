package com.example.smarttaskmanager

fun processTasks(tasks: List<Task>, block: (List<Task>) -> String): String {
    return block(tasks)
}

fun main() {
    val task_list = listOf(
        Task(name="Crear un contenedor", priority=3, estimatedHours=1, completed=false),
        Task(name="Configurar la red", priority=2, estimatedHours=2, completed=true),
        Task(name="Instalar software", priority=1, estimatedHours=3, completed=false),
        Task(name="Realizar pruebas", priority=4, estimatedHours=4, completed=true),
        Task(name="Documentar el proceso", priority=5, estimatedHours=2, completed=false),
        Task(name="Optimizar el rendimiento", priority=2, estimatedHours=5, completed=true),
        Task(name="Configurar el almacenamiento", priority=3, estimatedHours=2, completed=true),
        Task(name="Implementar seguridad", priority=1, estimatedHours=4, completed=false),
        Task(name="Monitorear el sistema", priority=4, estimatedHours=3, completed=true),
        Task(name="Actualizar el software", priority=5, estimatedHours=2, completed=true),
        Task(name="Realizar copias de seguridad", priority=2, estimatedHours=1, completed=false),
        Task(name="Desplegar en producción", priority=1, estimatedHours=4, completed=true),
    )

    val allTasksBuilder = StringBuilder()
    task_list.forEach { allTasksBuilder.appendLine(it) }
    val allTasksString = allTasksBuilder.toString().trim()

    val taskNames = task_list.map { it.name }.joinToString("\n")

    val highPriorityTasks = task_list.filter { it.priority >= 3 }.joinToString("\n") { it.name }

    val sortedTasks = processTasks(task_list) { list ->
        list.sortedByDescending { it.priority }.joinToString("\n") { "${it.name} (Prioridad: ${it.priority})" }
    }

    val averageHours = task_list.map { it.estimatedHours }.average()

    val searchResult = task_list.find { it.name == "Instalar software" }
    val searchResultString = searchResult?.let {
        "${it.name} -> Prioridad: ${it.priority}, Horas: ${it.estimatedHours}, Completada: ${it.completed}"
    } ?: "Tarea no encontrada"

    val taskToUpdate = task_list.find { it.name == "Instalar software" }
    val updatedTask = taskToUpdate?.copy(completed = true)

    println("""===== TASK MANAGER =====

All Tasks:
$allTasksString

Completed Tasks:
${task_list.filter { it.completed }.joinToString("\n") { it.name }}

Pending Tasks:
${task_list.filter { !it.completed }.joinToString("\n") { it.name }}

High Priority Tasks:
$highPriorityTasks

Task Names:
$taskNames

Tasks Sorted by Priority:
$sortedTasks

Total Estimated Hours:
${task_list.map { it.estimatedHours }.reduce { a, b -> a + b }}

Average Estimated Hours:
$averageHours

Search Result:
$searchResultString

Updated Task:
$updatedTask""".trimIndent())
}