package io.github.wawakaka

import io.github.wawakaka.data.factory.mockDailySalaryLists
import io.github.wawakaka.data.factory.mockEmployeeLevelList
import io.github.wawakaka.data.factory.mockEmployeeList
import io.github.wawakaka.data.factory.mockEmployeePositionList
import io.github.wawakaka.data.factory.mockEmployeeStatusList
import io.github.wawakaka.data.factory.mockRandomAttendance
import io.github.wawakaka.entity.Attendance
import io.github.wawakaka.entity.AttendanceStatus
import io.github.wawakaka.entity.DailySalary
import io.github.wawakaka.entity.Employee
import io.github.wawakaka.entity.EmployeeLevel
import io.github.wawakaka.entity.EmployeePosition
import io.github.wawakaka.entity.EmployeeStatus
import io.github.wawakaka.presentation.pickFromList
import io.github.wawakaka.presentation.printlnList
import io.github.wawakaka.presentation.promptInt
import io.github.wawakaka.presentation.selectEmployeeUuid

val employees: MutableList<Employee> = mockEmployeeList.toMutableList()
val attendances: MutableList<Attendance> = mockRandomAttendance().toMutableList()
val employeeLevels: MutableSet<EmployeeLevel> = mockEmployeeLevelList.toMutableSet()
val employeePositions: MutableSet<EmployeePosition> = mockEmployeePositionList.toMutableSet()
val employeeStatuses: MutableSet<EmployeeStatus> = mockEmployeeStatusList.toMutableSet()
val dailySalaries: MutableSet<DailySalary> = mockDailySalaryLists.toMutableSet()

fun showMenu() {
    while (true) {
        println("==== Employee Management ====")
        println("1. List Employees")
        println("2. Create New Employee")
        println("3. View Attendance")
        println("4. Update Attendance")
        println("5. Calculate Salary")
        println("6. Update Daily Salary")
        println("7. List Employee Levels")
        println("8. List Employee Positions")
        println("9. List Employee Statuses")
        println("0. Exit")
        print("Select an option: ")
        when (readLine()?.trim()) {
            "1" -> listEmployees()
            "2" -> createEmployeeFlow()
            "3" -> viewAttendanceFlow()
            "4" -> updateAttendanceFlow()
            "5" -> calculateSalaryFlow()
            "6" -> updateDailySalaryFlow()
            "7" -> printlnList("Employee Levels", employeeLevels.toList())
            "8" -> printlnList("Employee Positions", employeePositions.toList())
            "9" -> printlnList("Employee Statuses", employeeStatuses.toList())
            "0" -> {
                println("Goodbye!")
                return
            }

            else -> println("Invalid option. Please try again.")
        }
        println()
    }
}

private fun listEmployees() {
    if (employees.isEmpty()) {
        println("No employees found.")
        return
    }
    println("UUID | Name | Age | Level | Position | Status")
    employees.forEach { e ->
        println("${e.uuid} | ${e.name} | ${e.age} | ${e.level} | ${e.position} | ${e.status}")
    }
}

private fun createEmployeeFlow() {
    print("Enter name: ")
    val name = readLine()?.trim().orEmpty()

    val age = promptInt("Enter age (18-100): ", min = 18, max = 100) ?: return

    val level = pickFromList("Select level:", employeeLevels.toList()) ?: run {
        println("Cancelled.")
        return
    }

    val position = pickFromList("Select position:", employeePositions.toList()) ?: run {
        println("Cancelled.")
        return
    }

    val status = pickFromList("Select status:", employeeStatuses.toList()) ?: run {
        println("Cancelled.")
        return
    }

    val employee = Employee(
        uuid = java.util.UUID.randomUUID().toString(),
        name = name,
        age = age,
        level = level,
        position = position,
        status = status
    )

    employees.add(employee)
    println("Employee created successfully.")
}

private fun viewAttendanceFlow() {
    val uuid = selectEmployeeUuid() ?: return
    val records = attendances.filter { it.employeeUuid == uuid }
    if (records.isEmpty()) {
        println("No attendance records found for the selected employee.")
        return
    }
    println("Date | Status")
    records.sortedBy { it.date }.forEach { a ->
        println("${a.date} | ${a.status}")
    }
}

private fun updateAttendanceFlow() {
    val uuid = selectEmployeeUuid() ?: return
    print("Enter date (YYYY-MM-DD): ")
    val date = readLine()?.trim().orEmpty()
    if (date.isBlank()) {
        println("Date cannot be blank.")
        return
    }

    val statuses = enumValues<AttendanceStatus>().toList()
    val status = pickFromList("Select attendance status:", statuses) ?: run {
        println("Cancelled.")
        return
    }

    attendances.add(Attendance(employeeUuid = uuid, date = date, status = status))
    println("Attendance updated successfully.")
}

private fun calculateSalaryFlow() {
    employees.forEach { employee ->
        val perDay = dailySalaries
            .find { employee.level == it.level && employee.position == it.position }
            ?.let { it.base + it.bonus - it.deductions } ?: 0
        val payableDays = attendances.count {
            employee.uuid == it.employeeUuid &&
                    (it.status == AttendanceStatus.PRESENT || it.status == AttendanceStatus.PAID_LEAVE)
        }
        val salary = payableDays * perDay
        println("${employee.uuid} | ${employee.name} | ${employee.age} | ${employee.level} | ${employee.position} | ${employee.status} => Calculated Salary: $salary")
    }
}

private fun updateDailySalaryFlow() {
    if (employees.isEmpty()) {
        println("No employees available.")
        return
    }

    val uuid = selectEmployeeUuid() ?: return
    val employee = employees.find { it.uuid == uuid }
    if (employee == null) {
        println("Employee not found.")
        return
    }

    val base = promptInt("Enter base pay (per day): ", min = 0) ?: return
    val bonus = promptInt("Enter bonus (per day): ", min = 0) ?: return
    val deductions = promptInt("Enter deductions (per day): ", min = 0) ?: return

    val newSalary = DailySalary(
        level = employee.level,
        position = employee.position,
        base = base,
        bonus = bonus,
        deductions = deductions
    )

    dailySalaries.add(newSalary)
    println("Daily salary updated successfully.")
}

fun main() {
    showMenu()
}