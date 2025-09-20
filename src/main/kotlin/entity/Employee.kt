package io.github.wawakaka.entity

data class Employee(
    val uuid: String,
    val name: String,
    val age: Int,
    val status: EmployeeStatus,
    val level: EmployeeLevel,
    val position: EmployeePosition,
)

enum class EmployeeStatus { FULL_TIME, PART_TIME, CONTRACTOR }

enum class EmployeeLevel { JUNIOR, MID, SENIOR, LEAD }

enum class EmployeePosition { ENGINEER, MANAGER, DIRECTOR, VP, C_LEVEL }

enum class AttendanceStatus { ATTENDANCE, LATE, LEAVE }

data class Attendance(
    val uuid: String,
    val date: String,
    val status: AttendanceStatus
)

data class DailySalary(
    val base: Int,
    val bonus: Int,
    val deductions: Int,
    val status: EmployeeStatus,
    val level: EmployeeLevel,
    val position: EmployeePosition,
)