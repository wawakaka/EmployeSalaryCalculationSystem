package io.github.wawakaka

import io.github.wawakaka.entity.Attendance
import io.github.wawakaka.entity.Employee
import io.github.wawakaka.factory.mockDailySalaryLists
import io.github.wawakaka.factory.mockEmployeeList
import io.github.wawakaka.factory.mockRandomAttendance

fun main() {
    // Generate mock attendance data
    val mockAttendance = mockRandomAttendance()
    // sample employee
    val mockEmployee = mockEmployeeList[0]
    // Calculate salary
    runCatching {
        calculateSalary(employee = mockEmployee, attendances = mockAttendance).let {
            println("Salary: $it")
        }
    }.getOrElse {
        // Handle exception
        println("Error calculating salary: ${it.message}")
    }
}

/**
 * Calculate the monthly salary of an employee based on their attendance records.
 * Salary is calculated as:
 * - Full daily salary for each day marked as ATTENDANCE
 * - Half daily salary for each day marked as LATE
 * - No salary for days marked as LEAVE
 * - Daily salary is determined by the employee's level and position, adjusted for base pay, bonus, and deductions.
 * @param employee The employee whose salary is to be calculated.
 * @param attendances List of attendance records for the employee.
 * @return The total calculated salary for the employee for the month.
 * */
fun calculateSalary(employee: Employee, attendances: List<Attendance>): Int {
    // Find the daily salary configuration for the employee based on their level and position
    val dailySalary = mockDailySalaryLists.find { it.level == employee.level && it.position == employee.position }
        ?.let {
            (it.base + it.bonus - it.deductions)
        } // throw exception if not found
        ?: throw IllegalStateException("cannot find daily salary for level: ${employee.level} and position: ${employee.position}")
    // Count attendance types
    val attendanceCount =
        attendances.count { it.uuid == employee.uuid && it.status == io.github.wawakaka.entity.AttendanceStatus.ATTENDANCE }
    val lateCount =
        attendances.count { it.uuid == employee.uuid && it.status == io.github.wawakaka.entity.AttendanceStatus.LATE }
    val leaveCount =
        attendances.count { it.uuid == employee.uuid && it.status == io.github.wawakaka.entity.AttendanceStatus.LEAVE }
    println("Employee: ${employee.name}, attendanceCount: $attendanceCount, lateCount: $lateCount, leaveCount: $leaveCount")
    // Calculate total salary
    return (attendanceCount * dailySalary) + (lateCount * dailySalary / 2)
}