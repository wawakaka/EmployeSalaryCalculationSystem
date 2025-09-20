package io.github.wawakaka.presentation

import io.github.wawakaka.entity.AttendanceStatus
import io.github.wawakaka.entity.Employee
import io.github.wawakaka.entity.EmployeeLevel
import io.github.wawakaka.entity.EmployeePosition
import io.github.wawakaka.entity.EmployeeStatus

// ----------------- Helpers -----------------

fun prompt(label: String): String {
    print("$label: ")
    return readlnOrNull() ?: ""
}

fun promptNonBlank(label: String): String {
    while (true) {
        val value = prompt(label)
        if (value.isNotBlank()) return value
        println("Value cannot be blank.")
    }
}

fun promptInt(label: String): Int {
    while (true) {
        val value = prompt(label)
        value.toIntOrNull()?.let { return it }
        println("Please enter a valid integer.")
    }
}

fun promptEmployeeStatus(statusList: List<EmployeeStatus>): EmployeeStatus {
    val statuses = statusList.sortedBy { it.name }
    if (statuses.isEmpty()) {
        error("No employee statuses available.")
    }

    println("Select employee status:")
    statuses.forEachIndexed { index, status ->
        println("${index + 1}. ${status.name}")
    }

    while (true) {
        print("Enter number [1-${statuses.size}]: ")
        val choice = readLine()?.trim()?.toIntOrNull()
        if (choice != null && choice in 1..statuses.size) {
            return statuses[choice - 1]
        }
        println("Invalid selection. Please enter a number between 1 and ${statuses.size}.")
    }
}

fun promptEmployeeLevel(levelList: List<EmployeeLevel>): EmployeeLevel {
    val levels = levelList.sortedBy { it.name }
    if (levels.isEmpty()) {
        error("No employee levels available.")
    }

    println("Select employee level:")
    levels.forEachIndexed { index, level ->
        println("${index + 1}. ${level.name}")
    }

    while (true) {
        print("Enter number [1-${levels.size}]: ")
        val choice = readLine()?.trim()?.toIntOrNull()
        if (choice != null && choice in 1..levels.size) {
            return levels[choice - 1]
        }
        println("Invalid selection. Please enter a number between 1 and ${levels.size}.")
    }
}

fun promptEmployeePosition(positionList: List<EmployeePosition>): EmployeePosition {
    val positions = positionList.sortedBy { it.name }
    if (positions.isEmpty()) {
        error("No employee positions available.")
    }

    println("Select employee position:")
    positions.forEachIndexed { index, position ->
        println("${index + 1}. ${position.name}")
    }

    while (true) {
        print("Enter number [1-${positions.size}]: ")
        val choice = readLine()?.trim()?.toIntOrNull()
        if (choice != null && choice in 1..positions.size) {
            return positions[choice - 1]
        }
        println("Invalid selection. Please enter a number between 1 and ${positions.size}.")
    }

}

fun promptEmployee(employeeList: List<Employee>): Employee {
    val employees = employeeList.sortedBy { it.name }
    if (employees.isEmpty()) {
        error("No employees available.")
    }

    println("Select employee:")
    employees.forEachIndexed { index, employee ->
        println("${index + 1}. ${employee.name}")
    }

    while (true) {
        print("Enter number [1-${employees.size}]: ")
        val choice = readLine()?.trim()?.toIntOrNull()
        if (choice != null && choice in 1..employees.size) {
            return employees[choice - 1]
        }
        println("Invalid selection. Please enter a number between 1 and ${employees.size}.")
    }
}

fun promptAttendanceStatus(): AttendanceStatus {
    while (true) {
        val name = promptNonBlank("Attendance status (e.g., ATTENDANCE, ABSENCE, SICK, LATE)").trim().uppercase()
        try {
            return AttendanceStatus.valueOf(name)
        } catch (_: IllegalArgumentException) {
            println("Unknown status '$name'. Please enter a valid attendance status constant.")
        }
    }
}

fun fmtEmployee(e: Employee): String =
    "[${e.uuid}] ${e.name}, age=${e.age}, status=${e.status.name}, level=${e.level.name}, position=${e.position.name}"
