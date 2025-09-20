package io.github.wawakaka.entity

data class Employee(
    val uuid: String,
    val name: String,
    val age: Int,
    val status: EmployeeStatus,
    val level: EmployeeLevel,
    val position: EmployeePosition,
)

data class EmployeeStatus(val name: String)

data class EmployeeLevel(val name: String)

data class EmployeePosition(val name: String)

enum class AttendanceStatus { PRESENT, PAID_LEAVE, UNPAID_LEAVE }

data class Attendance(
    val employeeUuid: String,
    val date: String,
    val status: AttendanceStatus
)

data class DailySalary(
    val base: Int,
    val bonus: Int,
    val deductions: Int,
    val level: EmployeeLevel,
    val position: EmployeePosition,
)